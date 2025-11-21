package com.gameficating.model;

import org.springframework.data.annotation.Id;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "review")
public class Review
{
    @Id
    @Column(name = "id")
    private Long id;

    @Column(name = "grade")
    private Integer grade;

    @Column(name = "tittle", nullable = false)
    private String tittle;

    @Column(name = "decription", nullable = false)
    private String description;

    @Column(name = "student", nullable = false)
    private Student student;

    @Column(name = "course", nullable = false)
    private Course course;
}