package com.bookingcar.dto.request.identity;

import com.bookingcar.RoleCode;
import jakarta.validation.constraints.*;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Getter
@Setter
public class UserCreationRequest {

    @NotBlank(message = "USERNAME_INVALID")
    @Size(min = 6, message = "USERNAME_INVALID")
    private String username;

    @NotBlank(message = "PASSWORD_INVALID")
    @Size(min = 8, max = 72, message = "PASSWORD_INVALID")
    private String password;

    @NotBlank(message = "EMAIL_INVALID")
    @Email(message = "EMAIL_INVALID")
    @Size(max = 254)
    private String email;

    @NotBlank(message = "FIRST_NAME_BLANK")
    private String firstName;

    @NotBlank(message = "LAST_NAME_BLANK")
    private String lastName;

    @NotBlank(message = "PHONE_INVALID")
    @Pattern(regexp = "^\\d{10}$", message = "PHONE_VALID")
    private String phoneNumber;

    @NotNull(message = "ROLE_INVALID")
    private RoleCode role;

    private String licenseNumber;
}
