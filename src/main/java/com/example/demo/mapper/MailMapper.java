package com.example.demo.mapper;

import com.example.demo.domain.Mail;
import com.example.demo.jpa.JpaMail;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface MailMapper {

    @Mapping(target = "user", source = "jpaUser")
    Mail mailFromJpaMail(JpaMail jpaMail);

    @Mapping(target = "jpaUser", source = "user")
    JpaMail jpaMailFromMail(Mail mail);
}
