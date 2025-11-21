package com.gameficating.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "certificates")
public class Certificate
{
    @Id
    @Column(name = "id")
    private Long id;
    
    @Column(name = "Student")
    private Student student;

    @Column(name = "associated_course")
    private Course associatedCourse;
}