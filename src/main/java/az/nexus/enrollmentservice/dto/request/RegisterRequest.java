package az.nexus.enrollmentservice.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RegisterRequest {

    @NotBlank(message = "First name is required")
    private String name;

    @NotBlank(message = "Last name is required")
    private String surname;

    @Email(message = "Please provide a valid email address")
    @NotBlank(message = "Email field can not be empty")
    private String email;

    @NotBlank(message = "Please set a password")
    @Size(min = 6, message = "Password should be at least 6 characters long")
    private String password;
}