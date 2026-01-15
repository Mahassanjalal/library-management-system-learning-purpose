package io.bootify.library_management.model;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;
import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
public class LibraryEventDTO {

    private Integer eventId;

    @NotNull
    @Size(max = 255)
    private String eventName;

    @NotNull
    private LocalDate eventDate;

    private String description;

    private Integer branch;

}
