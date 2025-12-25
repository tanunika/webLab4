package backend.DTO;

import io.micronaut.serde.annotation.Serdeable;

@Serdeable
public class LoginResponse {
    private String token;

    public String getToken() {return token;}
    public void setToken(String token) {this.token = token;}
}
