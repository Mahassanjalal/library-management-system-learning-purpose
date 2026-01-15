package io.bootify.library_management.rest;

import io.bootify.library_management.model.FineDTO;
import io.bootify.library_management.model.UserType;
import io.bootify.library_management.service.BorrowingService;
import io.bootify.library_management.service.FineService;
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
@RequestMapping(value = "/api/fines", produces = MediaType.APPLICATION_JSON_VALUE)
@PreAuthorize("hasAnyAuthority('" + UserType.Fields.USER + "', '" + UserType.Fields.ADMIN + "')")
@SecurityRequirement(name = "bearer-jwt")
public class FineResource {

    private final FineService fineService;
    private final UserService userService;
    private final BorrowingService borrowingService;

    public FineResource(final FineService fineService, final UserService userService,
            final BorrowingService borrowingService) {
        this.fineService = fineService;
        this.userService = userService;
        this.borrowingService = borrowingService;
    }

    @GetMapping
    public ResponseEntity<List<FineDTO>> getAllFines() {
        return ResponseEntity.ok(fineService.findAll());
    }

    @GetMapping("/{fineId}")
    public ResponseEntity<FineDTO> getFine(@PathVariable(name = "fineId") final Integer fineId) {
        return ResponseEntity.ok(fineService.get(fineId));
    }

    @PostMapping
    @ApiResponse(responseCode = "201")
    public ResponseEntity<Integer> createFine(@RequestBody @Valid final FineDTO fineDTO) {
        final Integer createdFineId = fineService.create(fineDTO);
        return new ResponseEntity<>(createdFineId, HttpStatus.CREATED);
    }

    @PutMapping("/{fineId}")
    public ResponseEntity<Integer> updateFine(@PathVariable(name = "fineId") final Integer fineId,
            @RequestBody @Valid final FineDTO fineDTO) {
        fineService.update(fineId, fineDTO);
        return ResponseEntity.ok(fineId);
    }

    @DeleteMapping("/{fineId}")
    @ApiResponse(responseCode = "204")
    public ResponseEntity<Void> deleteFine(@PathVariable(name = "fineId") final Integer fineId) {
        fineService.delete(fineId);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/userValues")
    public ResponseEntity<Map<Integer, String>> getUserValues() {
        return ResponseEntity.ok(userService.getUserValues());
    }

    @GetMapping("/borrowingValues")
    public ResponseEntity<Map<Integer, Integer>> getBorrowingValues() {
        return ResponseEntity.ok(borrowingService.getBorrowingValues());
    }

}
