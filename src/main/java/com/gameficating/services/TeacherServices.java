package com.gameficating.services;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.gameficating.model.Class;
import com.gameficating.repository.TeacherRepository;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@RestController
@RequestMapping("/teacher")
public class TeacherServices 
{
    private final TeacherRepository teacherRepository;

    public TeacherServices(TeacherRepository teacherRepository) 
    {
        this.teacherRepository = teacherRepository;
    }

    @GetMapping("/search-all")
    public ResponseEntity<?> searchAll()
    {
        return ResponseEntity.ok(teacherRepository.findAll());
    }


    @DeleteMapping("delete/{id}")
    public ResponseEntity<Class> deletarclass(@PathVariable Long id) 
    {
        if(!teacherRepository.existsById(id))
        {
            return ResponseEntity.notFound().build();
        }

        teacherRepository.deleteById(id);
        return ResponseEntity.ok().build();
    }
}
