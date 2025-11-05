package shop.demo.exceptions;

public class NotConfirmedException extends RuntimeException {
    public NotConfirmedException() {
        super("Email не подтвержден!");
    }
}
