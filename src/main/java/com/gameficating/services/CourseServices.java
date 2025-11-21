package com.gameficating.services;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.gameficating.model.Course;
import com.gameficating.repository.CourseRepository;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;

@RestController
@RequestMapping("/course")
public class CourseServices 
{
    private final CourseRepository courseRepository;

    public CourseServices(CourseRepository courseRepository) 
    {
        this.courseRepository = courseRepository;
    }

    @GetMapping("/search-all")
    public ResponseEntity<?> searchAll()
    {
        return ResponseEntity.ok(courseRepository.findAll());
    }
    
    @PostMapping("/inserir")
    public ResponseEntity<Course> criarNovaCourse(@RequestBody Course clas)
    {
        return ResponseEntity.ok(courseRepository.save(clas));
    }

    @PutMapping("edit/{id}")
    public ResponseEntity<Course> editarCourse(@PathVariable Long id, @RequestBody Course novaCourse) 
    {
        return courseRepository.findById(id).map
        (
            clas -> 
            {
                clas.setName(novaCourse.getName());
                
                return ResponseEntity.ok(courseRepository.save(clas));
            }
        ).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("delete/{id}")
    public ResponseEntity<Course> deletarCourse(@PathVariable Long id) 
    {
        if(!courseRepository.existsById(id))
        {
            return ResponseEntity.notFound().build();
        }

        courseRepository.deleteById(id);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/name_filter/{name}")
    public ResponseEntity<List<Course>> searchByName(@PathVariable String name) 
    {
        return ResponseEntity.ok(courseRepository.findByName(name));
    }
}
