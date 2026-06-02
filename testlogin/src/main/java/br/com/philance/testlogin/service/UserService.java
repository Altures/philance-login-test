package br.com.philance.testlogin.service;

import br.com.philance.testlogin.repository.UserRepository;
import br.com.philance.testlogin.model.User;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Objects;
import java.util.Optional;

@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;

    @Transactional
    public User registerUser(String username, String password, String email, String document){

        User user = new User();
        user.setUsername(username);
        user.setPassword(password);
        user.setEmail(email);
        user.setDocument(document);

        return userRepository.save(user);
    }

    @Transactional
    public User showProfile(String email, String password){
        User user = userRepository.findByEmail(email)
                .orElseThrow(()-> new RuntimeException("User not found"));
        String userPassword = user.getPassword();
        if(Objects.equals(userPassword, password)){
            return user;
        }else{return null;}
    }
}
