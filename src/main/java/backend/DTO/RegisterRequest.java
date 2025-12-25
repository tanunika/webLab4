package backend.DTO;

import io.micronaut.serde.annotation.Serdeable;
import jakarta.validation.constraints.NotBlank;

@Serdeable
public class RegisterRequest {

    @NotBlank
    private String username;
    @NotBlank
    private String name;
    @NotBlank
    private String lastName;
    @NotBlank
    private String hashPassword;

    public String getUsername() {return username;}
    public void setUsername(String username) {this.username = username;}

    public String getName() {return name;}
    public void setName(String name) {this.name = name;}

    public String getLastName() {return lastName;}
    public  void setLastName(String lastName) {this.lastName = lastName;}

    public String getHashPassword() {return hashPassword;}
    public void setHashPassword(String hashPassword) {this.hashPassword = hashPassword;}

}
