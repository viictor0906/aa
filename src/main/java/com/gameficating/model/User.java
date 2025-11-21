package com.gameficating.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "users")
public class User 
{
    @Id
    @Column(name = "id")
    private Long id;

    @Column(name = "username", nullable = false)
    @NotBlank(message = "O campo username é obrigatorio")
    @Size(min = 3, max = 100, message = "O campo username deve ter entre 3 e 100 caracteres")
    private String username;

    @Column(name = "password", nullable = false)
    @NotBlank(message = "O campo password é obrigatorio")
    @Size(min = 3, max = 100, message = "O campo password deve ter entre 3 e 100 caracteres")
    private String password;

    @Column(name = "email", nullable = false)
    @NotBlank(message = "O campo email é obrigatorio")
    @Size(min = 3, max = 100, message = "O campo email deve ter entre 3 e 100 caracteres")
    private String email;

    @Column(name = "cpf", nullable = false)
    @NotBlank(message = "O campo cpf é obrigatorio")
    @Size(min = 3, max = 100, message = "O campo cpf deve ter entre 3 e 100 caracteres")
    private String cpf;

    private Boolean permission;

    public String getUsername() 
    {
        return username;
    }

    public void setUsername(String username) 
    {
        this.username = username;
    }

    public String getPassword() 
    {
        return password;
    }

    public void setPassword(String password) 
    {
        this.password = password;
    }

    public String getEmail() 
    {
        return email;
    }

    public void setEmail(String email) 
    {
        this.email = email;
    }

    public String getCpf() 
    {
        return cpf;
    }

    public void setCpf(String cpf) 
    {
        this.cpf = cpf;
    }

    public Boolean getPermission() 
    {
        return permission;
    }

    public void setPermission(Boolean permission) 
    {
        this.permission = permission;
    }
}