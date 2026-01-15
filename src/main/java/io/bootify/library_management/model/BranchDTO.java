package io.bootify.library_management.model;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
public class BranchDTO {

    private Integer branchId;

    @NotNull
    @Size(max = 255)
    private String branchName;

    private String address;

    @Size(max = 15)
    private String phoneNumber;

    @Size(max = 100)
    private String email;

}
