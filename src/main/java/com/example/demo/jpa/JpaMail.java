package com.example.demo.jpa;

import jakarta.persistence.*;

@Entity
public class JpaMail {
    @Id
    @GeneratedValue(strategy= GenerationType.AUTO)
    private Integer id;
    private String mailContent;
    @ManyToOne
    private JpaUser jpaUser;

    public JpaMail() {
    }

    public JpaMail(Integer id, String mailContent, JpaUser jpaUser) {
        this.id = id;
        this.mailContent = mailContent;
        this.jpaUser = jpaUser;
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

    public JpaUser getJpaUser() {
        return jpaUser;
    }

    public void setJpaUser(JpaUser jpaUser) {
        this.jpaUser = jpaUser;
    }
}
