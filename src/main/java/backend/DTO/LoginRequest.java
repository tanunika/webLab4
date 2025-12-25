package backend.DTO;

import io.micronaut.serde.annotation.Serdeable;
import jakarta.validation.constraints.NotBlank;

@Serdeable
public class LoginRequest {

    @NotBlank
    private String username;
    @NotBlank
    private String hashPassword;

    public String getUsername(){return username;}
    public void setUsername(String username) {this.username = username;}

    public String getHashPassword() {return hashPassword;}
    public void setHashPassword(String hashPassword) {this.hashPassword = hashPassword;}
}
