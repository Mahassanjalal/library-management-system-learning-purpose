package io.bootify.library_management.service;

import io.bootify.library_management.domain.RefreshToken;
import io.bootify.library_management.events.BeforeDeleteUser;
import io.bootify.library_management.repos.RefreshTokenRepository;
import io.bootify.library_management.util.ReferencedException;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;


@Service
public class RefreshTokenService {

    private final RefreshTokenRepository refreshTokenRepository;

    public RefreshTokenService(final RefreshTokenRepository refreshTokenRepository) {
        this.refreshTokenRepository = refreshTokenRepository;
    }

    @EventListener(BeforeDeleteUser.class)
    public void on(final BeforeDeleteUser event) {
        final ReferencedException referencedException = new ReferencedException();
        final RefreshToken userRefreshToken = refreshTokenRepository.findFirstByUserUserId(event.getUserId());
        if (userRefreshToken != null) {
            referencedException.setKey("user.refreshToken.user.referenced");
            referencedException.addParam(userRefreshToken.getId());
            throw referencedException;
        }
    }

}
