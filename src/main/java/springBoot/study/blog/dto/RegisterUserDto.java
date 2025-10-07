package springBoot.study.blog.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record RegisterUserDto(
        @NotBlank(message = "Phone number is required")
        @Size(min = 10, max = 20, message = "Phone number must be 10 to 20 digits")
        @Pattern(
                regexp = "^(\\+\\d{1,3}|00\\d{1,3})?\\d{10,15}$",
                message = "Phone number must be valid and may include a country code"
        )
        String phoneNumber,

        @NotBlank(message = "Password is required")
        String password,

        @NotBlank(message = "first name is required")
        @Size(min = 2, max = 50, message = "full name must be between 2 and 50 characters")
        @Pattern(regexp = "^[a-zA-Z\\s\\-']+$", message = "First name must contain only valid characters")
        String name,

        @Email(message = "Invalid email address")
        @NotBlank(message = "Email is required")
        String email,

        boolean isAdmin
) {
}
