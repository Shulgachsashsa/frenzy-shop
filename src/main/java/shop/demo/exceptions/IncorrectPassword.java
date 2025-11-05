package shop.demo.exceptions;


public class IncorrectPassword extends RuntimeException {
    public IncorrectPassword(){
        super("Неверный пароль!");
    }
}
