package com.gameficating.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.gameficating.model.Class;

public interface ClassRepository extends JpaRepository<Class, Long> 
{
    List<Class> findByName(String name);
} 