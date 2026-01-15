package io.bootify.library_management.model;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
public class PublisherDTO {

    private Integer publisherId;

    @NotNull
    @Size(max = 255)
    private String name;

    private String address;

    @Size(max = 15)
    private String phone;

    @Size(max = 100)
    private String email;

}
