package io.bootify.library_management.rest;

import io.bootify.library_management.model.ReservationDTO;
import io.bootify.library_management.model.UserType;
import io.bootify.library_management.service.BookService;
import io.bootify.library_management.service.ReservationService;
import io.bootify.library_management.service.UserService;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;
import java.util.List;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping(value = "/api/reservations", produces = MediaType.APPLICATION_JSON_VALUE)
@PreAuthorize("hasAnyAuthority('" + UserType.Fields.USER + "', '" + UserType.Fields.ADMIN + "')")
@SecurityRequirement(name = "bearer-jwt")
public class ReservationResource {

    private final ReservationService reservationService;
    private final UserService userService;
    private final BookService bookService;

    public ReservationResource(final ReservationService reservationService,
            final UserService userService, final BookService bookService) {
        this.reservationService = reservationService;
        this.userService = userService;
        this.bookService = bookService;
    }

    @GetMapping
    public ResponseEntity<List<ReservationDTO>> getAllReservations() {
        return ResponseEntity.ok(reservationService.findAll());
    }

    @GetMapping("/{reservationId}")
    public ResponseEntity<ReservationDTO> getReservation(
            @PathVariable(name = "reservationId") final Integer reservationId) {
        return ResponseEntity.ok(reservationService.get(reservationId));
    }

    @PostMapping
    @ApiResponse(responseCode = "201")
    public ResponseEntity<Integer> createReservation(
            @RequestBody @Valid final ReservationDTO reservationDTO) {
        final Integer createdReservationId = reservationService.create(reservationDTO);
        return new ResponseEntity<>(createdReservationId, HttpStatus.CREATED);
    }

    @PutMapping("/{reservationId}")
    public ResponseEntity<Integer> updateReservation(
            @PathVariable(name = "reservationId") final Integer reservationId,
            @RequestBody @Valid final ReservationDTO reservationDTO) {
        reservationService.update(reservationId, reservationDTO);
        return ResponseEntity.ok(reservationId);
    }

    @DeleteMapping("/{reservationId}")
    @ApiResponse(responseCode = "204")
    public ResponseEntity<Void> deleteReservation(
            @PathVariable(name = "reservationId") final Integer reservationId) {
        reservationService.delete(reservationId);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/userValues")
    public ResponseEntity<Map<Integer, String>> getUserValues() {
        return ResponseEntity.ok(userService.getUserValues());
    }

    @GetMapping("/bookValues")
    public ResponseEntity<Map<Integer, String>> getBookValues() {
        return ResponseEntity.ok(bookService.getBookValues());
    }

}
