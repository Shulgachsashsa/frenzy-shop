package shop.demo.exceptions;

public class BusyEmailException extends RuntimeException {
    public BusyEmailException() {
        super("Данный email уже существует!");
    }
}
