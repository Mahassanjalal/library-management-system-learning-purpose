package io.bootify.library_management.rest;

import io.bootify.library_management.model.AuthorDTO;
import io.bootify.library_management.model.UserType;
import io.bootify.library_management.service.AuthorService;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;
import java.util.List;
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
@RequestMapping(value = "/api/authors", produces = MediaType.APPLICATION_JSON_VALUE)
@PreAuthorize("hasAnyAuthority('" + UserType.Fields.USER + "', '" + UserType.Fields.ADMIN + "')")
@SecurityRequirement(name = "bearer-jwt")
public class AuthorResource {

    private final AuthorService authorService;

    public AuthorResource(final AuthorService authorService) {
        this.authorService = authorService;
    }

    @GetMapping
    public ResponseEntity<List<AuthorDTO>> getAllAuthors() {
        return ResponseEntity.ok(authorService.findAll());
    }

    @GetMapping("/{authorId}")
    public ResponseEntity<AuthorDTO> getAuthor(
            @PathVariable(name = "authorId") final Integer authorId) {
        return ResponseEntity.ok(authorService.get(authorId));
    }

    @PostMapping
    @ApiResponse(responseCode = "201")
    public ResponseEntity<Integer> createAuthor(@RequestBody @Valid final AuthorDTO authorDTO) {
        final Integer createdAuthorId = authorService.create(authorDTO);
        return new ResponseEntity<>(createdAuthorId, HttpStatus.CREATED);
    }

    @PutMapping("/{authorId}")
    public ResponseEntity<Integer> updateAuthor(
            @PathVariable(name = "authorId") final Integer authorId,
            @RequestBody @Valid final AuthorDTO authorDTO) {
        authorService.update(authorId, authorDTO);
        return ResponseEntity.ok(authorId);
    }

    @DeleteMapping("/{authorId}")
    @ApiResponse(responseCode = "204")
    public ResponseEntity<Void> deleteAuthor(
            @PathVariable(name = "authorId") final Integer authorId) {
        authorService.delete(authorId);
        return ResponseEntity.noContent().build();
    }

}
