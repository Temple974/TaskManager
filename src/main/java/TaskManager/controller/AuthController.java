package TaskManager.controller;

import TaskManager.model.User;
import TaskManager.model.User;
import TaskManager.Repository.UserRepository;
import TaskManager.Security.JwtUtil;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private PasswordEncoder passwordEncoder;


    @PostMapping("/register")
    public String register(@Valid @RequestBody User users) {
        users.setPassword(passwordEncoder.encode(users.getPassword()));
        users.setRole("ROLE_USER");
        userRepository.save(users);
        return "Пользователь зарегистрирован!";
    }


    @PostMapping("/login")
    public Map<String, String> login( @RequestBody User User) {
        User found = userRepository.findByEmail(User.getEmail());

        if (found == null || !passwordEncoder.matches(User.getPassword(), found.getPassword())) {
            throw new RuntimeException("Неверный email или пароль");
        }

        String token = jwtUtil.generateToken(found.getEmail());
        return Map.of("token", token);
    }
}