package shop.demo.exceptions;

public class InvalidCodeException extends RuntimeException {
    public InvalidCodeException() {
        super("Введен неверный код!");
    }
}
