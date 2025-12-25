package backend.controller;

import backend.Auth;
import backend.DTO.LoginRequest;
import backend.DTO.LoginResponse;
import backend.DTO.RegisterRequest;
import backend.Register;
import backend.domain.Users;
import backend.service.JWTToken;
import io.micronaut.http.HttpResponse;
import io.micronaut.http.MediaType;
import io.micronaut.http.MutableHttpResponse;
import io.micronaut.http.annotation.*;
import io.micronaut.security.annotation.Secured;
import io.micronaut.security.rules.SecurityRule;

import java.util.Date;
import java.util.Optional;
import java.util.function.ToDoubleBiFunction;

@Controller("/api/auth")
@Secured(SecurityRule.IS_ANONYMOUS) //доступ без авторизации
public class AuthController {

    private final Auth auth;
    private final Register register;
    private final JWTToken jwtToken;


    public AuthController(Auth auth, Register register, JWTToken jwtToken) {
        this.auth = auth;
        this.register = register;
        this.jwtToken = jwtToken;
    }
    @Get("/test")
    public HttpResponse<String> test() {
        return HttpResponse.ok("Server is working! Time: " + new Date());
    }

    @Post("/login")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public HttpResponse<LoginResponse> login(@Body LoginRequest request) {
        String username = request.getUsername();
        String hashPassword = request.getHashPassword();

        Optional<Users> resultLogin = auth.auth(username, hashPassword);
        if (resultLogin.isPresent()) {
            Users user = resultLogin.get();

            String token = jwtToken.generateToken(user.getUsername(), user.getId());
            LoginResponse response = new LoginResponse();
            response.setToken(token);
            return  HttpResponse.ok(response);
        } else {
            return HttpResponse.unauthorized();
        }
    }

    @Post("/register")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.TEXT_PLAIN)
    public MutableHttpResponse<String> register(@Body RegisterRequest request) {
        System.out.println("=== DEBUG REGISTER ===");
        System.out.println("Request received:");
        System.out.println("  username: " + request.getUsername());
        System.out.println("  name: " + request.getName());
        System.out.println("  lastName: " + request.getLastName());
        System.out.println("  password: " + request.getHashPassword());

        try {
            register.register(
                    request.getUsername(),
                    request.getName(),
                    request.getLastName(),
                    request.getHashPassword()  // или getPassword()
            );
            return HttpResponse.ok("успешная регистрация");
        } catch (Exception e) {
            System.out.println("ERROR: " + e.getMessage());
            e.printStackTrace();
            return HttpResponse.badRequest(e.getMessage());
        }
    }


}
