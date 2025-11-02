package shop.demo.services;

import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.AllArgsConstructor;
import shop.demo.dto.SigninRequest;
import shop.demo.dto.SignupRequest;
import shop.demo.entity.User;
import shop.demo.exceptions.IncorrectPassword;
import shop.demo.exceptions.PhoneAlreadyExists;
import shop.demo.exceptions.UsernameAlreadyExists;
import shop.demo.jwt.JwtCore;
import shop.demo.repositories.UserRepository;


@Service
@Transactional(readOnly = true)
@AllArgsConstructor
public class UserService {

    
    private UserRepository userRepository;
    private PasswordEncoder encoder;
    private JwtCore jwtCore;

    public User findUserByUsername(String username){
        return userRepository.findUserByUsername(username).orElseThrow(()-> new UsernameNotFoundException(username));
    }

    @Transactional
    public User createUser(SignupRequest request){
        if(userRepository.existsUserByUsername(request.getUsername())){
            throw new UsernameAlreadyExists(request.getUsername());
        }

        if(userRepository.existsUserByPhone(request.getPhone())){
            throw new PhoneAlreadyExists(request.getPhone());
        }

        User user = new User(null,request.getUsername(), request.getPhone(),encoder.encode(request.getPassword()), "ROLE_USER");//TODO: change role_user to another variable

        return userRepository.save(user);
    }

    
    public String signin(SigninRequest request){
        User user = findUserByUsername(request.getUsername());
        if(!encoder.matches(request.getPassword(),user.getPassword())){
            throw new IncorrectPassword(); 
        }
        
        return jwtCore.generateToken(user);
    }

}
