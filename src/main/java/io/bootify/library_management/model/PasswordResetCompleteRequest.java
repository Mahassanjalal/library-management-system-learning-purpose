package io.bootify.library_management.model;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.util.UUID;
import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
public class PasswordResetCompleteRequest {

    @NotNull
    private UUID uid;

    @NotNull
    @Size(max = 255)
    private String newPassword;

}
