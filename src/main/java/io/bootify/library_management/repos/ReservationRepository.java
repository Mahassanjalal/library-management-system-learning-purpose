package io.bootify.library_management.repos;

import io.bootify.library_management.domain.Reservation;
import org.springframework.data.jpa.repository.JpaRepository;


public interface ReservationRepository extends JpaRepository<Reservation, Integer> {

    Reservation findFirstByUserUserId(Integer userId);

    Reservation findFirstByBookBookId(Integer bookId);

}
