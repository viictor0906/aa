package com.gameficating.services;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.gameficating.model.Class;
import com.gameficating.repository.StudentRepository;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@RestController
@RequestMapping("/student")
public class StudentServices 
{
    private final StudentRepository studentRepository;

    public StudentServices(StudentRepository studentRepository) 
    {
        this.studentRepository = studentRepository;
    }

    @GetMapping("/search-all")
    public ResponseEntity<?> searchAll()
    {
        return ResponseEntity.ok(studentRepository.findAll());
    }

    @DeleteMapping("delete/{id}")
    public ResponseEntity<Class> deletarclass(@PathVariable Long id) 
    {
        if(!studentRepository.existsById(id))
        {
            return ResponseEntity.notFound().build();
        }

        studentRepository.deleteById(id);
        return ResponseEntity.ok().build();
    }
}
