package io.bootify.library_management.service;

import io.bootify.library_management.domain.Book;
import io.bootify.library_management.domain.Reservation;
import io.bootify.library_management.domain.User;
import io.bootify.library_management.events.BeforeDeleteBook;
import io.bootify.library_management.events.BeforeDeleteUser;
import io.bootify.library_management.model.ReservationDTO;
import io.bootify.library_management.repos.BookRepository;
import io.bootify.library_management.repos.ReservationRepository;
import io.bootify.library_management.repos.UserRepository;
import io.bootify.library_management.util.NotFoundException;
import io.bootify.library_management.util.ReferencedException;
import java.util.List;
import org.springframework.context.event.EventListener;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;


@Service
public class ReservationService {

    private final ReservationRepository reservationRepository;
    private final UserRepository userRepository;
    private final BookRepository bookRepository;

    public ReservationService(final ReservationRepository reservationRepository,
            final UserRepository userRepository, final BookRepository bookRepository) {
        this.reservationRepository = reservationRepository;
        this.userRepository = userRepository;
        this.bookRepository = bookRepository;
    }

    public List<ReservationDTO> findAll() {
        final List<Reservation> reservations = reservationRepository.findAll(Sort.by("reservationId"));
        return reservations.stream()
                .map(reservation -> mapToDTO(reservation, new ReservationDTO()))
                .toList();
    }

    public ReservationDTO get(final Integer reservationId) {
        return reservationRepository.findById(reservationId)
                .map(reservation -> mapToDTO(reservation, new ReservationDTO()))
                .orElseThrow(NotFoundException::new);
    }

    public Integer create(final ReservationDTO reservationDTO) {
        final Reservation reservation = new Reservation();
        mapToEntity(reservationDTO, reservation);
        return reservationRepository.save(reservation).getReservationId();
    }

    public void update(final Integer reservationId, final ReservationDTO reservationDTO) {
        final Reservation reservation = reservationRepository.findById(reservationId)
                .orElseThrow(NotFoundException::new);
        mapToEntity(reservationDTO, reservation);
        reservationRepository.save(reservation);
    }

    public void delete(final Integer reservationId) {
        final Reservation reservation = reservationRepository.findById(reservationId)
                .orElseThrow(NotFoundException::new);
        reservationRepository.delete(reservation);
    }

    private ReservationDTO mapToDTO(final Reservation reservation,
            final ReservationDTO reservationDTO) {
        reservationDTO.setReservationId(reservation.getReservationId());
        reservationDTO.setReservationDate(reservation.getReservationDate());
        reservationDTO.setStatus(reservation.getStatus());
        reservationDTO.setUser(reservation.getUser() == null ? null : reservation.getUser().getUserId());
        reservationDTO.setBook(reservation.getBook() == null ? null : reservation.getBook().getBookId());
        return reservationDTO;
    }

    private Reservation mapToEntity(final ReservationDTO reservationDTO,
            final Reservation reservation) {
        reservation.setReservationDate(reservationDTO.getReservationDate());
        reservation.setStatus(reservationDTO.getStatus());
        final User user = reservationDTO.getUser() == null ? null : userRepository.findById(reservationDTO.getUser())
                .orElseThrow(() -> new NotFoundException("user not found"));
        reservation.setUser(user);
        final Book book = reservationDTO.getBook() == null ? null : bookRepository.findById(reservationDTO.getBook())
                .orElseThrow(() -> new NotFoundException("book not found"));
        reservation.setBook(book);
        return reservation;
    }

    @EventListener(BeforeDeleteUser.class)
    public void on(final BeforeDeleteUser event) {
        final ReferencedException referencedException = new ReferencedException();
        final Reservation userReservation = reservationRepository.findFirstByUserUserId(event.getUserId());
        if (userReservation != null) {
            referencedException.setKey("user.reservation.user.referenced");
            referencedException.addParam(userReservation.getReservationId());
            throw referencedException;
        }
    }

    @EventListener(BeforeDeleteBook.class)
    public void on(final BeforeDeleteBook event) {
        final ReferencedException referencedException = new ReferencedException();
        final Reservation bookReservation = reservationRepository.findFirstByBookBookId(event.getBookId());
        if (bookReservation != null) {
            referencedException.setKey("book.reservation.book.referenced");
            referencedException.addParam(bookReservation.getReservationId());
            throw referencedException;
        }
    }

}
