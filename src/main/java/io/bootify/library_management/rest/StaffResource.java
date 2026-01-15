package io.bootify.library_management.rest;

import io.bootify.library_management.model.StaffDTO;
import io.bootify.library_management.model.UserType;
import io.bootify.library_management.service.StaffService;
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
@RequestMapping(value = "/api/staffs", produces = MediaType.APPLICATION_JSON_VALUE)
@PreAuthorize("hasAnyAuthority('" + UserType.Fields.USER + "', '" + UserType.Fields.ADMIN + "')")
@SecurityRequirement(name = "bearer-jwt")
public class StaffResource {

    private final StaffService staffService;
    private final UserService userService;

    public StaffResource(final StaffService staffService, final UserService userService) {
        this.staffService = staffService;
        this.userService = userService;
    }

    @GetMapping
    public ResponseEntity<List<StaffDTO>> getAllStaffs() {
        return ResponseEntity.ok(staffService.findAll());
    }

    @GetMapping("/{staffId}")
    public ResponseEntity<StaffDTO> getStaff(
            @PathVariable(name = "staffId") final Integer staffId) {
        return ResponseEntity.ok(staffService.get(staffId));
    }

    @PostMapping
    @ApiResponse(responseCode = "201")
    public ResponseEntity<Integer> createStaff(@RequestBody @Valid final StaffDTO staffDTO) {
        final Integer createdStaffId = staffService.create(staffDTO);
        return new ResponseEntity<>(createdStaffId, HttpStatus.CREATED);
    }

    @PutMapping("/{staffId}")
    public ResponseEntity<Integer> updateStaff(
            @PathVariable(name = "staffId") final Integer staffId,
            @RequestBody @Valid final StaffDTO staffDTO) {
        staffService.update(staffId, staffDTO);
        return ResponseEntity.ok(staffId);
    }

    @DeleteMapping("/{staffId}")
    @ApiResponse(responseCode = "204")
    public ResponseEntity<Void> deleteStaff(@PathVariable(name = "staffId") final Integer staffId) {
        staffService.delete(staffId);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/userValues")
    public ResponseEntity<Map<Integer, String>> getUserValues() {
        return ResponseEntity.ok(userService.getUserValues());
    }

}
