package shop.demo.controllers;

import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import lombok.AllArgsConstructor;
import shop.demo.dto.SignupRequest;
import shop.demo.dto.SigninRequest;
import shop.demo.dto.EmailVerificationRequest;
import shop.demo.services.UserService;

@RestController
@CrossOrigin(origins = "http://localhost:3000")
@RequestMapping("/auth")
@AllArgsConstructor
public class AuthController {

    private final UserService userService;

    @PostMapping("/signup")
    public ResponseEntity<?> signup(@RequestBody SignupRequest request) {
        try {
            userService.createUser(request);
            return ResponseEntity.ok().body(Map.of(
                "message", "Регистрация успешна. Проверьте email.",
                "success", true
            ));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of(
                "message", e.getMessage(),
                "success", false
            ));
        }
    }

    @PostMapping("/verify")
    public ResponseEntity<?> verify(@RequestBody EmailVerificationRequest request) {
        try {
            String token = userService.verifyEmailAndActivate(request.getEmail(), request.getCode());
            return ResponseEntity.ok().body(Map.of(
                "token", token,
                "message", "Email успешно подтвержден",
                "success", true
            ));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of(
                "message", e.getMessage(),
                "success", false
            ));
        }
    }

    @PostMapping("/signin")
    public ResponseEntity<?> signin(@RequestBody SigninRequest request) {
        try {
            String token = userService.signin(request);
            return ResponseEntity.ok().body(Map.of(
                "token", token,
                "message", "Вход выполнен успешно", 
                "success", true
            ));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of(
                "message", e.getMessage(),
                "success", false
            ));
        }
    }
}   