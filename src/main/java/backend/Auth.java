package backend;

import backend.domain.Users;
import backend.repositories.UserRepository;
import jakarta.inject.Singleton;
import org.mindrot.jbcrypt.BCrypt;
import java.util.Optional;

@Singleton
public class Auth {

    private final UserRepository userRepository;

    public Auth(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public Optional<Users> auth(String username, String hashPassword) {
        Optional<Users> usersOptional = userRepository.findByUsername(username);

        if (usersOptional.isPresent()){
            Users user = usersOptional.get();
            String memoryHash = user.getPasswordHash();

            if (BCrypt.checkpw(hashPassword, memoryHash)) {
                return Optional.of(user);
            }
        }
        return Optional.empty();
    }
}
