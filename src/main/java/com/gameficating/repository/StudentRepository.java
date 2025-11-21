package com.gameficating.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.gameficating.model.Student;

public interface StudentRepository extends JpaRepository<Student, Long> 
{
    List<Student> findByName(String name);
} 