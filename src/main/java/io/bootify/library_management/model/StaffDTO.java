package io.bootify.library_management.model;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;
import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
public class StaffDTO {

    private Integer staffId;

    @NotNull
    @Size(max = 50)
    private String role;

    private LocalDate employmentDate;

    private Integer user;

}
