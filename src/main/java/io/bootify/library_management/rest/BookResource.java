package io.bootify.library_management.rest;

import io.bootify.library_management.model.BookDTO;
import io.bootify.library_management.model.UserType;
import io.bootify.library_management.service.AuthorService;
import io.bootify.library_management.service.BookService;
import io.bootify.library_management.service.CategoryService;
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
@RequestMapping(value = "/api/books", produces = MediaType.APPLICATION_JSON_VALUE)
@PreAuthorize("hasAnyAuthority('" + UserType.Fields.USER + "', '" + UserType.Fields.ADMIN + "')")
@SecurityRequirement(name = "bearer-jwt")
public class BookResource {

    private final BookService bookService;
    private final CategoryService categoryService;
    private final AuthorService authorService;

    public BookResource(final BookService bookService, final CategoryService categoryService,
            final AuthorService authorService) {
        this.bookService = bookService;
        this.categoryService = categoryService;
        this.authorService = authorService;
    }

    @GetMapping
    public ResponseEntity<List<BookDTO>> getAllBooks() {
        return ResponseEntity.ok(bookService.findAll());
    }

    @GetMapping("/{bookId}")
    public ResponseEntity<BookDTO> getBook(@PathVariable(name = "bookId") final Integer bookId) {
        return ResponseEntity.ok(bookService.get(bookId));
    }

    @PostMapping
    @ApiResponse(responseCode = "201")
    public ResponseEntity<Integer> createBook(@RequestBody @Valid final BookDTO bookDTO) {
        final Integer createdBookId = bookService.create(bookDTO);
        return new ResponseEntity<>(createdBookId, HttpStatus.CREATED);
    }

    @PutMapping("/{bookId}")
    public ResponseEntity<Integer> updateBook(@PathVariable(name = "bookId") final Integer bookId,
            @RequestBody @Valid final BookDTO bookDTO) {
        bookService.update(bookId, bookDTO);
        return ResponseEntity.ok(bookId);
    }

    @DeleteMapping("/{bookId}")
    @ApiResponse(responseCode = "204")
    public ResponseEntity<Void> deleteBook(@PathVariable(name = "bookId") final Integer bookId) {
        bookService.delete(bookId);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/categoryValues")
    public ResponseEntity<Map<Integer, String>> getCategoryValues() {
        return ResponseEntity.ok(categoryService.getCategoryValues());
    }

    @GetMapping("/bookAuthorAuthorsValues")
    public ResponseEntity<Map<Integer, String>> getBookAuthorAuthorsValues() {
        return ResponseEntity.ok(authorService.getAuthorValues());
    }

    @GetMapping("/bookCategoryCategoriesValues")
    public ResponseEntity<Map<Integer, String>> getBookCategoryCategoriesValues() {
        return ResponseEntity.ok(categoryService.getCategoryValues());
    }

}
