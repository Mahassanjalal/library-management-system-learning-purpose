package io.bootify.library_management.service;

import io.bootify.library_management.domain.RefreshToken;
import io.bootify.library_management.domain.User;
import io.bootify.library_management.repos.RefreshTokenRepository;
import io.bootify.library_management.repos.UserRepository;
import io.bootify.library_management.util.InvalidTokenException;
import java.time.Duration;
import java.time.OffsetDateTime;
import java.util.UUID;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;


@Service
@Slf4j
public class JwtRefreshTokenService {

    private static final Duration REFRESH_TOKEN_VALIDITY = Duration.ofMinutes(60);
    private static final Duration REMEMBER_ME_TOKEN_VALIDITY = Duration.ofDays(180);

    private final UserRepository userRepository;
    private final RefreshTokenRepository refreshTokenRepository;

    public JwtRefreshTokenService(final UserRepository userRepository,
            final RefreshTokenRepository refreshTokenRepository) {
        this.userRepository = userRepository;
        this.refreshTokenRepository = refreshTokenRepository;
    }

    public String generateRefreshToken(final Integer userUserId, final boolean rememberMe) {
        final User user = userRepository.findById(userUserId).orElseThrow();
        final UUID newToken = UUID.randomUUID();
        final RefreshToken refreshToken = new RefreshToken();
        refreshToken.setToken(newToken);
        refreshToken.setExpiryDate(OffsetDateTime.now().plus(rememberMe ? REMEMBER_ME_TOKEN_VALIDITY : REFRESH_TOKEN_VALIDITY));
        refreshToken.setUser(user);
        refreshTokenRepository.save(refreshToken);
        return newToken.toString();
    }

    public String validateRefreshTokenAndGetUsername(final String givenToken) {
        final RefreshToken refreshToken = refreshTokenRepository.findByTokenAndExpiryDateAfter(UUID.fromString(givenToken), OffsetDateTime.now());
        if (refreshToken == null) {
            log.warn("refresh token invalid");
            throw new InvalidTokenException();
        }
        return refreshToken.getUser().getEmail();
    }

}
