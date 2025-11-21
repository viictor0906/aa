package com.gameficating.services;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.gameficating.model.Admin;
import com.gameficating.model.Course;
import com.gameficating.model.User;
import com.gameficating.repository.AdminRepository;

@RestController
public class PermissionServices {
    private final AdminRepository adminRepository;
    private final User user;

    public PermissionServices(AdminRepository adminRepository, User user) 
    {
        this.adminRepository = adminRepository;
        this.user = user;
    }

    @GetMapping("/search-admin/{name}")
    public Boolean findByName(@PathVariable String name) 
    {
        var adminFound = adminRepository.findByName(name);

        if (adminFound != null)
        {
            return true;
        }
        else
        {
            return false;
        }
    }
    
    @GetMapping("/verify-admin/{name}")
    public void VerifyAdmin(@PathVariable String name)
    {
        if(findByName(name) == true)
        {
            user.setPermission(true);
        }
        else
        {
            user.setPermission(false);
        }
    }
}