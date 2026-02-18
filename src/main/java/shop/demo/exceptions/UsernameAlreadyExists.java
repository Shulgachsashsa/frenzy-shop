package shop.demo.exceptions;

public class UsernameAlreadyExists extends RuntimeException{
    public UsernameAlreadyExists(String username) {
        super("Данный пользователь с никнеймом: '"+username+"' уже существует!");
    }
}
