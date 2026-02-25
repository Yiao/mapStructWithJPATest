package com.example.demo.controler;

import com.example.demo.application.UserManagement;
import com.example.demo.domain.User;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class UserExposition {
    @Autowired
    UserManagement userManagement;
    @PostMapping("/save")
    public User saveUserWithMails(@RequestBody User user){
        return userManagement.saveUser(user);
    }

    @PutMapping("/user")
    public User updateUserWithMails(@RequestBody User user) {
        return userManagement.updateUser(user);
    }
}
