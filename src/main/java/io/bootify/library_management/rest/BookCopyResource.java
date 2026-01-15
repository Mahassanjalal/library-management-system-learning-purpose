package io.bootify.library_management.rest;

import io.bootify.library_management.model.BookCopyDTO;
import io.bootify.library_management.model.UserType;
import io.bootify.library_management.service.BookCopyService;
import io.bootify.library_management.service.BookService;
import io.bootify.library_management.service.BranchService;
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
@RequestMapping(value = "/api/bookCopies", produces = MediaType.APPLICATION_JSON_VALUE)
@PreAuthorize("hasAnyAuthority('" + UserType.Fields.USER + "', '" + UserType.Fields.ADMIN + "')")
@SecurityRequirement(name = "bearer-jwt")
public class BookCopyResource {

    private final BookCopyService bookCopyService;
    private final BookService bookService;
    private final BranchService branchService;

    public BookCopyResource(final BookCopyService bookCopyService, final BookService bookService,
            final BranchService branchService) {
        this.bookCopyService = bookCopyService;
        this.bookService = bookService;
        this.branchService = branchService;
    }

    @GetMapping
    public ResponseEntity<List<BookCopyDTO>> getAllBookCopies() {
        return ResponseEntity.ok(bookCopyService.findAll());
    }

    @GetMapping("/{copyId}")
    public ResponseEntity<BookCopyDTO> getBookCopy(
            @PathVariable(name = "copyId") final Integer copyId) {
        return ResponseEntity.ok(bookCopyService.get(copyId));
    }

    @PostMapping
    @ApiResponse(responseCode = "201")
    public ResponseEntity<Integer> createBookCopy(
            @RequestBody @Valid final BookCopyDTO bookCopyDTO) {
        final Integer createdCopyId = bookCopyService.create(bookCopyDTO);
        return new ResponseEntity<>(createdCopyId, HttpStatus.CREATED);
    }

    @PutMapping("/{copyId}")
    public ResponseEntity<Integer> updateBookCopy(
            @PathVariable(name = "copyId") final Integer copyId,
            @RequestBody @Valid final BookCopyDTO bookCopyDTO) {
        bookCopyService.update(copyId, bookCopyDTO);
        return ResponseEntity.ok(copyId);
    }

    @DeleteMapping("/{copyId}")
    @ApiResponse(responseCode = "204")
    public ResponseEntity<Void> deleteBookCopy(
            @PathVariable(name = "copyId") final Integer copyId) {
        bookCopyService.delete(copyId);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/bookValues")
    public ResponseEntity<Map<Integer, String>> getBookValues() {
        return ResponseEntity.ok(bookService.getBookValues());
    }

    @GetMapping("/branchValues")
    public ResponseEntity<Map<Integer, String>> getBranchValues() {
        return ResponseEntity.ok(branchService.getBranchValues());
    }

}
