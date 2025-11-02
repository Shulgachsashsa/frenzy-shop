package shop.demo.exceptions;

public class PhoneAlreadyExists extends RuntimeException{
    public PhoneAlreadyExists(String phone){
        super("Phone number'"+phone+"' already exists");
    }
}
