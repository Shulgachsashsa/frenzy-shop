package shop.demo.exceptions;

public class NotExistsEmailExcpetion extends RuntimeException {
    public NotExistsEmailExcpetion() {
        super("Данный email не зарегистрирован!");
    }
}
