package com.example.tileapp.repository;

import com.example.tileapp.model.Person;
import com.example.tileapp.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface PersonRepository extends JpaRepository<Person, Long> {
    List<Person> findByUserId(Long userId);
}