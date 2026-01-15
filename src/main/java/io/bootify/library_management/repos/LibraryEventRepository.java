package io.bootify.library_management.repos;

import io.bootify.library_management.domain.LibraryEvent;
import org.springframework.data.jpa.repository.JpaRepository;


public interface LibraryEventRepository extends JpaRepository<LibraryEvent, Integer> {

    LibraryEvent findFirstByBranchBranchId(Integer branchId);

}
