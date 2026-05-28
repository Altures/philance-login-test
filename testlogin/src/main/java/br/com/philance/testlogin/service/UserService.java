package br.com.philance.testlogin.service;

import br.com.philance.testlogin.repository.UserRepository;
import br.com.philance.testlogin.model.User;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;

    @Transactional
    public User registerUser(String username, String password, String email, String document, char type){

        User user = new User();
        user.setUsername(username);
        user.setPassword(password);
        user.setEmail(email);
        user.setDocument(document);
        user.setType(type);

        return userRepository.save(user);
    }
}
