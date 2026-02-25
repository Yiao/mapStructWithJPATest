package com.example.demo.domain;

import java.util.List;

public class User {

    private Integer id;

    private String username;

    private List<Mail> mailList;

    public User() {
    }

    public User(Integer id, String username, List<Mail> mailList) {
        this.id = id;
        this.username = username;
        this.mailList = mailList;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public List<Mail> getMailList() {
        return mailList;
    }

    public void setMailList(List<Mail> mailList) {
        this.mailList = mailList;
    }
}
