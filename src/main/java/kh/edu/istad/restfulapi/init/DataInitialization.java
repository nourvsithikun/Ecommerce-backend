package kh.edu.istad.restfulapi.init;

import jakarta.annotation.PostConstruct;
import kh.edu.istad.restfulapi.model.User;
import kh.edu.istad.restfulapi.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class DataInitialization {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @PostConstruct
    void init() {
        if (userRepository.count() == 0) {
            userRepository.saveAll(List.of(
                    demoUser("admin", "Administrator", true),
                    demoUser("editor", "Editor", true),
                    demoUser("viewer", "Viewer", false)
            ));
        }
    }

    private User demoUser(String username, String fullName, boolean active) {
        User user = new User();
        user.setUsername(username);
        user.setFullName(fullName);
        user.setIsActive(active);
        user.setPassword(passwordEncoder.encode(UUID.randomUUID().toString()));
        return user;
    }

}
