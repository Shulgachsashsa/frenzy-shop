package shop.demo.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import lombok.AllArgsConstructor;
import shop.demo.dto.AdminUserCreateRequest;
import shop.demo.entity.User;
import shop.demo.repositories.UserRepository;

@RestController
@RequestMapping("/api/admin/users")
@AllArgsConstructor
public class AdminUserController {
    
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @PostMapping
    public ResponseEntity<?> createUser(@RequestBody AdminUserCreateRequest request) {
        try {
            if (userRepository.findUserByUsername(request.getUsername()).isPresent()) {
                return ResponseEntity.badRequest().body("Пользователь с таким именем уже существует");
            }
            
            if (userRepository.findByEmail(request.getEmail()).isPresent()) {
                return ResponseEntity.badRequest().body("Пользователь с таким email уже существует");
            }

            User user = new User();
            user.setUsername(request.getUsername());
            user.setEmail(request.getEmail());
            user.setPassword(passwordEncoder.encode(request.getPassword()));
            user.setRoleUser(request.getRole());
            user.setEnabled(true);
            User savedUser = userRepository.save(user);
            return ResponseEntity.ok().body("Пользователь успешно создан: " + savedUser.getUsername());
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.badRequest().body("Ошибка создания пользователя: " + e.getMessage());
        }
    }
}