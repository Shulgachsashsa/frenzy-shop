package shop.demo.exceptions;

public class FailSendMail extends RuntimeException {
    public FailSendMail() {
        super("Ошибка отправки email!");
    }
}
