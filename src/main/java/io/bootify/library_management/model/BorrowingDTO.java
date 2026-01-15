package io.bootify.library_management.model;

import jakarta.validation.constraints.Size;
import java.time.LocalDate;
import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
public class BorrowingDTO {

    private Integer borrowingId;

    private LocalDate borrowDate;

    private LocalDate dueDate;

    private LocalDate returnDate;

    @Size(max = 255)
    private String status;

    private Integer user;

    private Integer book;

}
