package in.baalaji.authify.io;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;

//Client will send this
@Data
@AllArgsConstructor
public class ProfileRequest {
    @NotBlank(message = "Name should not be blank")
    private String name;
    @Email(message = "Enter Valid Email Address")
    @NotNull
    private String email;
    @Size(min = 6, message = "Must be min 6 digit")
    private String password;
}
