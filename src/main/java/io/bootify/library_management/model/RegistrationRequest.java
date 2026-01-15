package io.bootify.library_management.model;

import io.bootify.library_management.util.WebUtils;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;
import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
public class RegistrationRequest {

    @NotNull
    @Size(max = 50)
    private String firstName;

    @NotNull
    @Size(max = 50)
    private String lastName;

    @NotNull
    @Size(max = 100)
    @Email(regexp = WebUtils.EMAIL_PATTERN)
    @RegistrationRequestEmailUnique
    private String email;

    @NotNull
    @Size(max = 72)
    private String password;

    @Size(max = 15)
    private String phoneNumber;

    private String address;

    @NotNull
    private UserType userType;

    private LocalDate membershipDate;

}
