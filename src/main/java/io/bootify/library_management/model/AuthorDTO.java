package io.bootify.library_management.model;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
public class AuthorDTO {

    private Integer authorId;

    @NotNull
    @Size(max = 255)
    private String name;

}
