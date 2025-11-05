package shop.demo.exceptions;

public class UserNotFoundException extends RuntimeException {
    public UserNotFoundException() {
        super("Данный пользователь не найден!");
    }

    public UserNotFoundException(String username) {
        super("Пользователь: " + username + " не найден!");
    }
}
