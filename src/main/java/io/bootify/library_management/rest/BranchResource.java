package io.bootify.library_management.rest;

import io.bootify.library_management.model.BranchDTO;
import io.bootify.library_management.model.UserType;
import io.bootify.library_management.service.BranchService;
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
@RequestMapping(value = "/api/branches", produces = MediaType.APPLICATION_JSON_VALUE)
@PreAuthorize("hasAuthority('" + UserType.Fields.ADMIN + "')")
@SecurityRequirement(name = "bearer-jwt")
public class BranchResource {

    private final BranchService branchService;

    public BranchResource(final BranchService branchService) {
        this.branchService = branchService;
    }

    @GetMapping
    public ResponseEntity<List<BranchDTO>> getAllBranches() {
        return ResponseEntity.ok(branchService.findAll());
    }

    @GetMapping("/{branchId}")
    public ResponseEntity<BranchDTO> getBranch(
            @PathVariable(name = "branchId") final Integer branchId) {
        return ResponseEntity.ok(branchService.get(branchId));
    }

    @PostMapping
    @ApiResponse(responseCode = "201")
    public ResponseEntity<Integer> createBranch(@RequestBody @Valid final BranchDTO branchDTO) {
        final Integer createdBranchId = branchService.create(branchDTO);
        return new ResponseEntity<>(createdBranchId, HttpStatus.CREATED);
    }

    @PutMapping("/{branchId}")
    public ResponseEntity<Integer> updateBranch(
            @PathVariable(name = "branchId") final Integer branchId,
            @RequestBody @Valid final BranchDTO branchDTO) {
        branchService.update(branchId, branchDTO);
        return ResponseEntity.ok(branchId);
    }

    @DeleteMapping("/{branchId}")
    @ApiResponse(responseCode = "204")
    public ResponseEntity<Void> deleteBranch(
            @PathVariable(name = "branchId") final Integer branchId) {
        branchService.delete(branchId);
        return ResponseEntity.noContent().build();
    }

}
