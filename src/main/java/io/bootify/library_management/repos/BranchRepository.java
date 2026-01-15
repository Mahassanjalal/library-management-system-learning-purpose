package io.bootify.library_management.repos;

import io.bootify.library_management.domain.Branch;
import org.springframework.data.jpa.repository.JpaRepository;


public interface BranchRepository extends JpaRepository<Branch, Integer> {
}
