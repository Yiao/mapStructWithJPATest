package com.example.demo.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

public class Mail {

    private Integer id;

    private String mailContent;

    @JsonIgnoreProperties("mailList")
    private User user;

    public Mail() {
    }

    public Mail(Integer id, String mailContent, User user) {
        this.id = id;
        this.mailContent = mailContent;
        this.user = user;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getMailContent() {
        return mailContent;
    }

    public void setMailContent(String mailContent) {
        this.mailContent = mailContent;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }
}
