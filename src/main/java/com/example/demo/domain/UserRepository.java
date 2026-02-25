package com.example.demo.domain;

import com.example.demo.jpa.JpaUser;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<JpaUser,Integer> {

    @EntityGraph(attributePaths = {"jpaMailList"})
    Optional<JpaUser> findById(Integer id);
}
