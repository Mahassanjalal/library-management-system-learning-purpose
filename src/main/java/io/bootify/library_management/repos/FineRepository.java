package io.bootify.library_management.repos;

import io.bootify.library_management.domain.Fine;
import org.springframework.data.jpa.repository.JpaRepository;


public interface FineRepository extends JpaRepository<Fine, Integer> {

    Fine findFirstByUserUserId(Integer userId);

    Fine findFirstByBorrowingBorrowingId(Integer borrowingId);

}
