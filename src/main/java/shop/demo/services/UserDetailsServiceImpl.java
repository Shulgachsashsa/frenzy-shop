package shop.demo.services;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import shop.demo.entity.User;
import shop.demo.exceptions.NotConfirmedEmailException;
import shop.demo.exceptions.UserNotFoundException;
import shop.demo.repositories.UserRepository;

@Service
public class UserDetailsServiceImpl implements UserDetailsService {
 
    private UserRepository userRepository;

    public UserDetailsServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user = userRepository.findUserByUsername(username).orElseThrow
            (() -> new UserNotFoundException(username));
        if (!user.isEnabled()) {
            throw new NotConfirmedEmailException();
        }
        return org.springframework.security.core.userdetails.User.builder()
                .username(user.getUsername())
                .password(user.getPassword())
                .authorities(user.getRoleUser())
                .disabled(!user.isEnabled())
                .build();
    }
    
}
