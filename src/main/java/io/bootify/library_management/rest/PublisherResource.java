package io.bootify.library_management.rest;

import io.bootify.library_management.model.PublisherDTO;
import io.bootify.library_management.model.UserType;
import io.bootify.library_management.service.PublisherService;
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
@RequestMapping(value = "/api/publishers", produces = MediaType.APPLICATION_JSON_VALUE)
@PreAuthorize("hasAnyAuthority('" + UserType.Fields.USER + "', '" + UserType.Fields.ADMIN + "')")
@SecurityRequirement(name = "bearer-jwt")
public class PublisherResource {

    private final PublisherService publisherService;

    public PublisherResource(final PublisherService publisherService) {
        this.publisherService = publisherService;
    }

    @GetMapping
    public ResponseEntity<List<PublisherDTO>> getAllPublishers() {
        return ResponseEntity.ok(publisherService.findAll());
    }

    @GetMapping("/{publisherId}")
    public ResponseEntity<PublisherDTO> getPublisher(
            @PathVariable(name = "publisherId") final Integer publisherId) {
        return ResponseEntity.ok(publisherService.get(publisherId));
    }

    @PostMapping
    @ApiResponse(responseCode = "201")
    public ResponseEntity<Integer> createPublisher(
            @RequestBody @Valid final PublisherDTO publisherDTO) {
        final Integer createdPublisherId = publisherService.create(publisherDTO);
        return new ResponseEntity<>(createdPublisherId, HttpStatus.CREATED);
    }

    @PutMapping("/{publisherId}")
    public ResponseEntity<Integer> updatePublisher(
            @PathVariable(name = "publisherId") final Integer publisherId,
            @RequestBody @Valid final PublisherDTO publisherDTO) {
        publisherService.update(publisherId, publisherDTO);
        return ResponseEntity.ok(publisherId);
    }

    @DeleteMapping("/{publisherId}")
    @ApiResponse(responseCode = "204")
    public ResponseEntity<Void> deletePublisher(
            @PathVariable(name = "publisherId") final Integer publisherId) {
        publisherService.delete(publisherId);
        return ResponseEntity.noContent().build();
    }

}
