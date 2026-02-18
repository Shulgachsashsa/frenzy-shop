package shop.demo.exceptions;

public class FailedSendMail extends RuntimeException {
    public FailedSendMail() {
        super("Ошибка отправки email!");
    }
}
