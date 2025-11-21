package com.gameficating.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "classes")
public class Class 
{
    @Id
    @Column(name = "id")
    private Long id;

    @NotBlank(message = "O campo nome é obrigatorio")
    @Size(min = 3, max = 100, message = "O campo nome deve ter entre 3 e 100 caracteres")
    private String name;

    @NotBlank(message = "O campo descrição é obrigatorio")
    @Size(min = 3, max = 100, message = "O campo descrição deve ter entre 3 e 100 caracteres")
    private String description;

    @NotBlank(message = "O campo duração é obrigatorio")
    @Size(min = 3, max = 100, message = "O campo duração deve ter entre 3 e 100 caracteres")
    private Integer duration;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Integer getDuration() {
        return duration;
    }

    public void setDuration(Integer duration) {
        this.duration = duration;
    }
}