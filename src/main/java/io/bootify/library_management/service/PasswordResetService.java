package io.bootify.library_management.service;

import io.bootify.library_management.domain.User;
import io.bootify.library_management.model.PasswordResetCompleteRequest;
import io.bootify.library_management.model.PasswordResetRequest;
import io.bootify.library_management.repos.UserRepository;
import io.bootify.library_management.util.WebUtils;
import java.time.OffsetDateTime;
import java.util.Map;
import java.util.UUID;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.util.Assert;


@Service
@Slf4j
public class PasswordResetService {

    private final MailService mailService;
    private final PasswordEncoder passwordEncoder;
    private final UserRepository userRepository;

    public PasswordResetService(final MailService mailService,
            final PasswordEncoder passwordEncoder, final UserRepository userRepository) {
        this.mailService = mailService;
        this.passwordEncoder = passwordEncoder;
        this.userRepository = userRepository;
    }

    private boolean hasValidRequest(final User user) {
        return user != null && user.getResetUid() != null && 
                user.getResetUidStart().plusWeeks(1).isAfter(OffsetDateTime.now());
    }

    public void startProcess(final PasswordResetRequest passwordResetRequest) {
        log.info("received password reset request for {}", passwordResetRequest.getEmail());

        final User user = userRepository.findByEmailIgnoreCase(passwordResetRequest.getEmail());
        if (user == null) {
            log.warn("user {} not found", passwordResetRequest.getEmail());
            return;
        }

        // keep existing uid if still valid
        if (!hasValidRequest(user)) {
            user.setResetUid(UUID.randomUUID());
        }
        user.setResetUidStart(OffsetDateTime.now());
        userRepository.save(user);

        mailService.sendMail(passwordResetRequest.getEmail(), WebUtils.getMessage("passwordReset.mail.subject"),
                WebUtils.renderTemplate("/mails/passwordReset", Map.of("passwordResetUid", user.getResetUid())));
    }

    public boolean isValidPasswordResetUid(final UUID passwordResetUid) {
        final User user = userRepository.findByResetUid(passwordResetUid);
        if (hasValidRequest(user)) {
            return true;
        }
        log.warn("invalid password reset uid {}", passwordResetUid);
        return false;
    }

    public void completeProcess(final PasswordResetCompleteRequest passwordResetCompleteRequest) {
        final User user = userRepository.findByResetUid(passwordResetCompleteRequest.getUid());
        Assert.isTrue(hasValidRequest(user), "invalid update password request");

        log.warn("updating password for user {}", user.getEmail());

        user.setPassword(passwordEncoder.encode(passwordResetCompleteRequest.getNewPassword()));
        user.setResetUid(null);
        user.setResetUidStart(null);
        userRepository.save(user);
    }

}
