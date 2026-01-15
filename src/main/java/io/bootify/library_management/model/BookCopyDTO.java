package io.bootify.library_management.model;

import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
public class BookCopyDTO {

    private Integer copyId;

    @Size(max = 255)
    private String status;

    private Integer book;

    private Integer branch;

}
