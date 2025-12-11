package in.baalaji.authify.io;

import lombok.AllArgsConstructor;
import lombok.Data;

//Client will send this
@Data
@AllArgsConstructor
public class ProfileRequest {
    private String name;
    private String email;
    private String password;
}
