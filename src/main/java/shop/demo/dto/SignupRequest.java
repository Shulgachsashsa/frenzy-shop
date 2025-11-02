package shop.demo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class SignupRequest {
    private String userName;
    private String password;
    private String role;
    private String phone;
}