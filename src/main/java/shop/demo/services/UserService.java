package shop.demo.services;

import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.AllArgsConstructor;
import shop.demo.dto.SigninRequest;
import shop.demo.dto.SignupRequest;
import shop.demo.entity.User;
import shop.demo.exceptions.IncorrectPassword;
import shop.demo.exceptions.UsernameAlreadyExists;
import shop.demo.jwt.JwtCore;
import shop.demo.repositories.UserRepository;

@Service
@Transactional(readOnly = true)
@AllArgsConstructor
public class UserService {

    private UserRepository userRepository;
    private PasswordEncoder encoder;
    private JwtCore jwtCore;
    private final EmailCodeService emailCodeService;
    private final EmailService emailService;

    public User findUserByUsername(String username) {
        return userRepository.findUserByUsername(username).orElseThrow(() -> new UsernameNotFoundException(username));
    }

    @Transactional
    public void sendVerificationCode(String email) {
        if (!userRepository.existsUserByEmail(email)) {
            throw new RuntimeException("Данный email не зарегистрирован!"); // поменять
        }
        String code = emailCodeService.generateCode(email);
        emailService.sendVerificationCode(email, code);
    }

    @Transactional
    public void verifyEmail(String email, String code) {
        if (!emailCodeService.isValid(email, code)) {
            throw new RuntimeException("Неверный код!");
        }
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Пользователь не найден!"));
        user.setEnabled(true);
        userRepository.save(user);
        emailCodeService.invalidate(email);
    }

    @Transactional
    public User createUser(SignupRequest request) {
        if (userRepository.existsUserByUsername(request.getUsername())) {
            throw new UsernameAlreadyExists(request.getUsername());
        }
        if (userRepository.existsUserByEmail(request.getEmail())) {
            throw new RuntimeException("Email уже используется");
        }
        User user = new User();
        user.setUsername(request.getUsername());
        user.setEmail(request.getEmail());
        user.setPassword(encoder.encode(request.getPassword()));
        user.setRoleUser("ROLE_USER");
        user.setEnabled(false);
        return userRepository.save(user);
    }

    public String signin(SigninRequest request) {
        User user = userRepository.findUserByUsername(request.getUsername())
                .orElseThrow(() -> new UsernameNotFoundException("Пользователь не найден"));

        if (!user.isEnabled()) {
            throw new RuntimeException("Email не подтверждён");
        }

        if (!encoder.matches(request.getPassword(), user.getPassword())) {
            throw new IncorrectPassword();
        }

        return jwtCore.generateToken(user);
    }

}
