package io.bootify.library_management.repos;

import io.bootify.library_management.domain.Borrowing;
import org.springframework.data.jpa.repository.JpaRepository;


public interface BorrowingRepository extends JpaRepository<Borrowing, Integer> {

    Borrowing findFirstByUserUserId(Integer userId);

    Borrowing findFirstByBookBookId(Integer bookId);

}
