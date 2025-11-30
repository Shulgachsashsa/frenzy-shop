package shop.demo.exceptions;

public class NotConfirmedEmailException extends RuntimeException {
    public NotConfirmedEmailException() {
        super("Email не подтвержден!");
    }
}
