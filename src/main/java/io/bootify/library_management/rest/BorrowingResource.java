package io.bootify.library_management.rest;

import io.bootify.library_management.model.BorrowingDTO;
import io.bootify.library_management.model.UserType;
import io.bootify.library_management.service.BookService;
import io.bootify.library_management.service.BorrowingService;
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
@RequestMapping(value = "/api/borrowings", produces = MediaType.APPLICATION_JSON_VALUE)
@PreAuthorize("hasAnyAuthority('" + UserType.Fields.USER + "', '" + UserType.Fields.ADMIN + "')")
@SecurityRequirement(name = "bearer-jwt")
public class BorrowingResource {

    private final BorrowingService borrowingService;
    private final UserService userService;
    private final BookService bookService;

    public BorrowingResource(final BorrowingService borrowingService, final UserService userService,
            final BookService bookService) {
        this.borrowingService = borrowingService;
        this.userService = userService;
        this.bookService = bookService;
    }

    @GetMapping
    public ResponseEntity<List<BorrowingDTO>> getAllBorrowings() {
        return ResponseEntity.ok(borrowingService.findAll());
    }

    @GetMapping("/{borrowingId}")
    public ResponseEntity<BorrowingDTO> getBorrowing(
            @PathVariable(name = "borrowingId") final Integer borrowingId) {
        return ResponseEntity.ok(borrowingService.get(borrowingId));
    }

    @PostMapping
    @ApiResponse(responseCode = "201")
    public ResponseEntity<Integer> createBorrowing(
            @RequestBody @Valid final BorrowingDTO borrowingDTO) {
        final Integer createdBorrowingId = borrowingService.create(borrowingDTO);
        return new ResponseEntity<>(createdBorrowingId, HttpStatus.CREATED);
    }

    @PutMapping("/{borrowingId}")
    public ResponseEntity<Integer> updateBorrowing(
            @PathVariable(name = "borrowingId") final Integer borrowingId,
            @RequestBody @Valid final BorrowingDTO borrowingDTO) {
        borrowingService.update(borrowingId, borrowingDTO);
        return ResponseEntity.ok(borrowingId);
    }

    @DeleteMapping("/{borrowingId}")
    @ApiResponse(responseCode = "204")
    public ResponseEntity<Void> deleteBorrowing(
            @PathVariable(name = "borrowingId") final Integer borrowingId) {
        borrowingService.delete(borrowingId);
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
