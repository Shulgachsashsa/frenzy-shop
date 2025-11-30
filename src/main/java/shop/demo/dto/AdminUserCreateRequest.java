package shop.demo.dto;

import lombok.*;

@Data
public class AdminUserCreateRequest {
    private String username;
    private String password;
    private String email;
    private String role;
}