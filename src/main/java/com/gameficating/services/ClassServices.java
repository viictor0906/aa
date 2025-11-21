package com.gameficating.services;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.gameficating.model.Class;
import com.gameficating.repository.ClassRepository;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;

@RestController
@RequestMapping("/class")
public class ClassServices 
{
    private final ClassRepository classRepository;

    public ClassServices(ClassRepository classRepository) 
    {
        this.classRepository = classRepository;
    }

    @GetMapping("/search-all")
    public ResponseEntity<?> searchAll()
    {
        return ResponseEntity.ok(classRepository.findAll());
    }
    
    @PostMapping("/inserir")
    public ResponseEntity<Class> criarNovaclass(@RequestBody Class clas)
    {
        return ResponseEntity.ok(classRepository.save(clas));
    }

    @PutMapping("edit/{id}")
    public ResponseEntity<Class> editarclass(@PathVariable Long id, @RequestBody Class novaclass) 
    {
        return classRepository.findById(id).map
        (
            clas -> 
            {
                clas.setName(novaclass.getName());
                
                return ResponseEntity.ok(classRepository.save(clas));
            }
        ).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("delete/{id}")
    public ResponseEntity<Class> deletarclass(@PathVariable Long id) 
    {
        if(!classRepository.existsById(id))
        {
            return ResponseEntity.notFound().build();
        }

        classRepository.deleteById(id);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/name_filter/{name}")
    public ResponseEntity<List<Class>> searchByName(@PathVariable String name) 
    {
        return ResponseEntity.ok(classRepository.findByName(name));
    }
}
