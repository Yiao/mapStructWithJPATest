package com.example.demo.jpa;

import jakarta.persistence.*;

import java.util.List;

@Entity
public class JpaUser {
    @Id
    @GeneratedValue(strategy= GenerationType.AUTO)
    private Integer id;
    private String username;
    @OneToMany(mappedBy = "jpaUser", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<JpaMail> jpaMailList;

    public JpaUser() {
    }

    public JpaUser(Integer id, String username, List<JpaMail> jpaMailList) {
        this.id = id;
        this.username = username;
        this.jpaMailList = jpaMailList;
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

    public List<JpaMail> getJpaMailList() {
        return jpaMailList;
    }

    public void setJpaMailList(List<JpaMail> jpaMailList) {
        this.jpaMailList = jpaMailList;
    }
}
