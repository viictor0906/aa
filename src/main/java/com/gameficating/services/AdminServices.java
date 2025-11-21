package com.gameficating.services;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.gameficating.model.Class;
import com.gameficating.repository.AdminRepository;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;

import org.springframework.web.bind.annotation.PathVariable;

@RestController
@RequestMapping("/admin")
public class AdminServices 
{
    private final AdminRepository adminRepository;

    public AdminServices(AdminRepository adminRepository) 
    {
        this.adminRepository = adminRepository;
    }

    @GetMapping("/search-all")
    public ResponseEntity<?> searchAll()
    {
        return ResponseEntity.ok(adminRepository.findAll());
    }

    @DeleteMapping("delete/{id}")
    public ResponseEntity<Class> deletarclass(@PathVariable Long id) 
    {
        if(!adminRepository.existsById(id))
        {
            return ResponseEntity.notFound().build();
        }

        adminRepository.deleteById(id);
        return ResponseEntity.ok().build();
    }
}