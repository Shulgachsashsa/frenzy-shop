package shop.demo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class SigninRequest {

    private String username;
    private String password;
    private String role;
    private String phone;
}   
