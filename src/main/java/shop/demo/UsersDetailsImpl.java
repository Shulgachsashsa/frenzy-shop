package shop.demo;

import java.util.Collection;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import lombok.AllArgsConstructor;
import lombok.Data;
import shop.demo.entity.User;

@Data
@AllArgsConstructor
public class UsersDetailsImpl implements UserDetails {
    private Long id;
    private String userName;
    private String phone;
    private String password;
    private String role;

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        throw new UnsupportedOperationException("Unimplemented method 'getAuthorities'");
    }

    public static UsersDetailsImpl build(User user) {
        return new UsersDetailsImpl(
            user.getId(),
            user.getUserName(),
            user.getPhone(),
            user.getPassword(),
            user.getRoleUser());
    }

    @Override
    public String getPassword() {
        throw new UnsupportedOperationException("Unimplemented method 'getPassword'");
    }

    @Override
    public String getUsername() {
        throw new UnsupportedOperationException("Unimplemented method 'getUsername'");
    }
    
}
