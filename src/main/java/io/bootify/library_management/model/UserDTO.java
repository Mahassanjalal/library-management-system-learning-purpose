package io.bootify.library_management.model;

import io.bootify.library_management.util.WebUtils;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.Set;
import java.util.UUID;
import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
public class UserDTO {

    private Integer userId;

    @NotNull
    @Size(max = 50)
    private String firstName;

    @NotNull
    @Size(max = 50)
    private String lastName;

    @NotNull
    @Size(max = 100)
    @Email(regexp = WebUtils.EMAIL_PATTERN)
    private String email;

    @NotNull
    @Size(max = 100)
    private String password;

    @Size(max = 15)
    private String phoneNumber;

    @NotNull
    private UserType userType;

    private LocalDate membershipDate;

    @Size(max = 255)
    @UserExternalIdUnique
    private String externalId;

    @Size(max = 255)
    private String loginType;

    @UserResetUidUnique
    private UUID resetUid;

    private OffsetDateTime resetUidStart;

    private Set<AddressDTO> userAddresses;

}
