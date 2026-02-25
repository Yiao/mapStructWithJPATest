package com.example.demo.domain;

import com.example.demo.jpa.JpaMail;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MailRepository extends JpaRepository<JpaMail, Integer> {
}
