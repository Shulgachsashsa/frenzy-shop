package shop.demo.exceptions;


public class IncorrectPassword extends RuntimeException {
    public IncorrectPassword(){
        super("Your password is incorrect");
    }
}
