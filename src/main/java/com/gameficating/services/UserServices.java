package com.gameficating.services;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.gameficating.model.Class;
import com.gameficating.model.User;
import com.gameficating.repository.UserRepository;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping("/user")
public class UserServices 
{
    private final UserRepository userRepository;

    public UserServices(UserRepository userRepository) 
    {
        this.userRepository = userRepository;
    }

    @GetMapping("/search-all")
    public ResponseEntity<?> searchAll()
    {
        return ResponseEntity.ok(userRepository.findAll());
    }
    
    @PutMapping("edit/{id}")
    public ResponseEntity<User> editUser(@PathVariable Long id, @RequestBody User newUser) 
    {
        return userRepository.findById(id).map
        (
            user -> 
            {
                user.setUsername(newUser.getUsername());
                
                return ResponseEntity.ok(userRepository.save(user));
            }
        ).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("delete/{id}")
    public ResponseEntity<Class> deletarclass(@PathVariable Long id) 
    {
        if(!userRepository.existsById(id))
        {
            return ResponseEntity.notFound().build();
        }

        userRepository.deleteById(id);
        return ResponseEntity.ok().build();
    }
}
