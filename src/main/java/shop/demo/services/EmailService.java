package shop.demo.services;

import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import jakarta.mail.internet.MimeMessage;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class EmailService {
    private final JavaMailSender mailSender;

    public void sendVerificationCode(String to, String code) {
        try {
            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, "utf-8");
            helper.setFrom("sanyashulgach@gmail.com", "FrenzyShop");
            helper.setTo(to);
            helper.setSubject("Подтверждение регистрации");
            helper.setText("Ваш код подтверждения: " + code);
            mailSender.send(message);
            System.out.println("Email успешно отправлен!");
        } catch (Exception e) {
            System.err.println("ОШИБКА ОТПРАВКИ EMAIL: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
