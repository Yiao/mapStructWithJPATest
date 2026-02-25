package com.example.demo.application;

import com.example.demo.domain.User;
import com.example.demo.domain.UserRepository;
import com.example.demo.jpa.JpaMail;
import com.example.demo.jpa.JpaUser;
import com.example.demo.mapper.UserMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class UserManagement {
    @Autowired
    UserRepository userRepository;
    @Autowired
    UserMapper userMapper;

    public User saveUser(User user) {
        JpaUser savedUser = saveOrUpdateInternal(user);
        // 重新查询以加载关联的邮件列表
        JpaUser userWithMails = userRepository.findById(savedUser.getId())
                .orElseThrow(() -> new RuntimeException("User not found after save"));
        return userMapper.userFromJpaUser(userWithMails);
    }

    public User updateUser(User user) {
        if (user.getId() == null) {
            throw new IllegalArgumentException("User id must not be null for update");
        }
        if (!userRepository.existsById(user.getId())) {
            throw new IllegalArgumentException("User with id " + user.getId() + " does not exist");
        }

        JpaUser savedUser = saveOrUpdateInternal(user);
        // 重新查询以加载关联的邮件列表
        JpaUser userWithMails = userRepository.findById(savedUser.getId())
                .orElseThrow(() -> new RuntimeException("User not found after update"));
        return userMapper.userFromJpaUser(userWithMails);
    }

    private JpaUser saveOrUpdateInternal(User user) {
        JpaUser jpaUser = userMapper.jpaUserFromUser(user);

        if (jpaUser.getJpaMailList() != null) {
            for (JpaMail jpaMail : jpaUser.getJpaMailList()) {
                jpaMail.setJpaUser(jpaUser);
            }
        }

        return userRepository.save(jpaUser);
    }
}
