package shop.demo.services;

import java.io.UnsupportedEncodingException;

import org.springframework.mail.MailException;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import lombok.RequiredArgsConstructor;
import shop.demo.exceptions.FailedSendMail;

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
            helper.setSubject("Подтверждение email");
            helper.setText("Ваш код подтверждения: " + code);
            System.out.println(message);
            mailSender.send(message);
        } catch (MailException | UnsupportedEncodingException | MessagingException e) {
            throw new FailedSendMail();
        }
    }
}
