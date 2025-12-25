package backend;

import backend.domain.*;
import backend.exeptions.UserAlreadyExistExeption;
import backend.repositories.*;
import jakarta.inject.Singleton;
import io.micronaut.transaction.annotation.Transactional;
import jakarta.validation.constraints.NotBlank;
import org.mindrot.jbcrypt.BCrypt;

import java.util.Optional;

@Singleton
public class Register {

    private final UserRepository userRepository;

    public Register(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Transactional
    public void register(@NotBlank String username,
                         @NotBlank String name,
                         @NotBlank String lastName,
                         @NotBlank String hashPassword) {

        System.out.println("=== REGISTER START (with DB) ===");

        // Проверка, существует ли пользователь
        Optional<Users> usersOptional = userRepository.findByUsername(username);
        if (usersOptional.isPresent()) {
            System.out.println("ERROR: User already exists in DB: " + username);
            throw new UserAlreadyExistExeption();
        }

        // Хэширование пароля
        String hashedPassword = BCrypt.hashpw(hashPassword, BCrypt.gensalt());

        // Создание и сохранение нового пользователя
        Users user = new Users(username, name, lastName, hashedPassword);
        userRepository.save(user);

        System.out.println("=== REGISTER SUCCESS (saved to DB) ===");
    }
}