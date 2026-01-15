package io.bootify.library_management.repos;

import io.bootify.library_management.domain.RefreshToken;
import java.time.OffsetDateTime;
import java.util.UUID;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;


public interface RefreshTokenRepository extends JpaRepository<RefreshToken, Long> {

    @EntityGraph(attributePaths = "user")
    RefreshToken findByTokenAndExpiryDateAfter(UUID token, OffsetDateTime expiryDate);

    RefreshToken findFirstByUserUserId(Integer userId);

}
