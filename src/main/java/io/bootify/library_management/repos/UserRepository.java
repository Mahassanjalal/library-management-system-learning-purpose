package io.bootify.library_management.repos;

import io.bootify.library_management.domain.User;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;


public interface UserRepository extends JpaRepository<User, Integer> {

    User findByEmailIgnoreCase(String email);

    User findByResetUid(UUID resetUid);

    User findByExternalId(String externalId);

    boolean existsByEmailIgnoreCase(String email);

    boolean existsByExternalIdIgnoreCase(String externalId);

    boolean existsByResetUid(UUID resetUid);

}
