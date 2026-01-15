package io.bootify.library_management.rest;

import io.bootify.library_management.model.LibraryEventDTO;
import io.bootify.library_management.model.UserType;
import io.bootify.library_management.service.BranchService;
import io.bootify.library_management.service.LibraryEventService;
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
@RequestMapping(value = "/api/libraryEvents", produces = MediaType.APPLICATION_JSON_VALUE)
@PreAuthorize("hasAuthority('" + UserType.Fields.ADMIN + "')")
@SecurityRequirement(name = "bearer-jwt")
public class LibraryEventResource {

    private final LibraryEventService libraryEventService;
    private final BranchService branchService;

    public LibraryEventResource(final LibraryEventService libraryEventService,
            final BranchService branchService) {
        this.libraryEventService = libraryEventService;
        this.branchService = branchService;
    }

    @GetMapping
    public ResponseEntity<List<LibraryEventDTO>> getAllLibraryEvents() {
        return ResponseEntity.ok(libraryEventService.findAll());
    }

    @GetMapping("/{eventId}")
    public ResponseEntity<LibraryEventDTO> getLibraryEvent(
            @PathVariable(name = "eventId") final Integer eventId) {
        return ResponseEntity.ok(libraryEventService.get(eventId));
    }

    @PostMapping
    @ApiResponse(responseCode = "201")
    public ResponseEntity<Integer> createLibraryEvent(
            @RequestBody @Valid final LibraryEventDTO libraryEventDTO) {
        final Integer createdEventId = libraryEventService.create(libraryEventDTO);
        return new ResponseEntity<>(createdEventId, HttpStatus.CREATED);
    }

    @PutMapping("/{eventId}")
    public ResponseEntity<Integer> updateLibraryEvent(
            @PathVariable(name = "eventId") final Integer eventId,
            @RequestBody @Valid final LibraryEventDTO libraryEventDTO) {
        libraryEventService.update(eventId, libraryEventDTO);
        return ResponseEntity.ok(eventId);
    }

    @DeleteMapping("/{eventId}")
    @ApiResponse(responseCode = "204")
    public ResponseEntity<Void> deleteLibraryEvent(
            @PathVariable(name = "eventId") final Integer eventId) {
        libraryEventService.delete(eventId);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/branchValues")
    public ResponseEntity<Map<Integer, String>> getBranchValues() {
        return ResponseEntity.ok(branchService.getBranchValues());
    }

}
