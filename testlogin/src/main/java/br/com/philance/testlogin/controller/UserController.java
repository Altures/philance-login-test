package br.com.philance.testlogin.controller;

import br.com.philance.testlogin.DTO.LoginDTO;
import br.com.philance.testlogin.DTO.RegisterNewUserDTO;
import br.com.philance.testlogin.model.User;
import br.com.philance.testlogin.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/register-user")
    public User registerUser(@RequestBody RegisterNewUserDTO dto){
        return userService.registerUser(dto.username(),dto.password(),dto.email(),dto.document());
    }

    @GetMapping("/login-user")
    public User showProfile(@RequestBody LoginDTO dto){
        return userService.showProfile(dto.email(), dto.password());
    }
}
