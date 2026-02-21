package com.business.project.dto;

import com.business.project.enums.Gender;
import com.business.project.enums.Role;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.web.multipart.MultipartFile;

import javax.validation.constraints.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RegistrationDto {
    private long id;
    @NotNull(message = "this should not be null")
    private String fristName;
    @NotNull(message = "this should not be null")
    private String lastName;
    @Pattern(regexp = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$", message = "this should have @ symbol")
    private String email;
    @NotNull(message = "Gender should not be null")
    private Gender gender;
    @Digits(integer = 10, fraction = 0)
    private String phoneNumber;
    @NotBlank(message = "Password is required")
    @Size(min = 8, max = 20, message = "Password must be between 8 and 20 characters")
    @Pattern(
            regexp = "^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z])(?=.*[@#$%^&+=!]).{8,20}$",
            message = "Password must contain at least one uppercase letter, one lowercase letter, one digit, and one special character"
    )
    private String password;
    @NotNull(message = "Role should not be null")
    private Role role;
    private MultipartFile userImage;
}
