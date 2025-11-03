package shop.demo.services;

import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class EmailService {
    private final JavaMailSender mailSender;

    public void sendVerificationCode(String to, String code) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(to);
        message.setSubject("Подтверждение регистрации");
        message.setText("Ваш код подтверждения: " + code);
        try {
            mailSender.send(message);
            System.out.println("Email успешно отправлен!");
        } catch (Exception e) {
            System.err.println("ОШИБКА ОТПРАВКИ EMAIL: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
