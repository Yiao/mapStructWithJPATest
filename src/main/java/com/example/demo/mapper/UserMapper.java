package com.example.demo.mapper;

import com.example.demo.domain.User;
import com.example.demo.jpa.JpaUser;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring", uses = MailMapper.class)
public interface UserMapper {

    @Mapping(target = "mailList", source = "jpaMailList")
    User userFromJpaUser(JpaUser jpaUser);

    @Mapping(target = "jpaMailList", source = "mailList")
    JpaUser jpaUserFromUser(User user);
}
