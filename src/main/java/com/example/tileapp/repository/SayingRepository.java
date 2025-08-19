package com.example.tileapp.repository;

import com.example.tileapp.model.Saying;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SayingRepository extends JpaRepository<Saying, Long> {
}