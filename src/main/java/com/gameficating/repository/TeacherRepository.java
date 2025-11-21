package com.gameficating.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.gameficating.model.Teacher;

public interface TeacherRepository extends JpaRepository<Teacher, Long> 
{
    List<Teacher> findByName(String name);
} 