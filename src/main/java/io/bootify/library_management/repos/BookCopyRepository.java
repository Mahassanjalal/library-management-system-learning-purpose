package io.bootify.library_management.repos;

import io.bootify.library_management.domain.BookCopy;
import org.springframework.data.jpa.repository.JpaRepository;


public interface BookCopyRepository extends JpaRepository<BookCopy, Integer> {

    BookCopy findFirstByBookBookId(Integer bookId);

    BookCopy findFirstByBranchBranchId(Integer branchId);

}
