package io.bootify.library_management.repos;

import io.bootify.library_management.domain.Staff;
import org.springframework.data.jpa.repository.JpaRepository;


public interface StaffRepository extends JpaRepository<Staff, Integer> {

    Staff findFirstByUserUserId(Integer userId);

}
