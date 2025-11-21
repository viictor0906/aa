package com.gameficating.model;

import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "courses")
public class Course
{
    @Id
    @Column(name = "id")
    private Long id;

    @Column(name = "name", nullable = false)
    @NotBlank(message = "O campo nome é obrigatorio")
    @Size(min = 3, max = 100, message = "O campo nome deve ter entre 3 e 100 caracteres")
    private String name;

    @Column(name = "description", nullable = false)
    @NotBlank(message = "O campo descrição é obrigatorio")
    @Size(min = 3, max = 100, message = "O campo descrição deve ter entre 3 e 100 caracteres")
    private String description;

    @Column(name = "preço", nullable = false)
    @NotBlank(message = "O campo preço é obrigatorio")
    private Float price;

    @Column(name = "conclusionPercentage", nullable = false)
    private Float conclusionPercentage;

    List<Class> classList;
    List<Student> studentList;
    List<Teacher> teacherList;
    List<Review> reviewList;
    List<Certificate> certificateList;

    public List<Class> getClassList() 
    {
        return classList;
    }

    public void setClassList(List<Class> classList) 
    {
        this.classList = classList;
    }

    public List<Student> getStudentList() 
    {
        return studentList;
    }

    public void setStudentList(List<Student> studentList) 
    {
        this.studentList = studentList;
    }

    public List<Teacher> getTeacherList() 
    {
        return teacherList;
    }

    public void setTeacherList(List<Teacher> teacherList) 
    {
        this.teacherList = teacherList;
    }

    public List<Review> getReviewList() 
    {
        return reviewList;
    }

    public void setReviewList(List<Review> reviewList) 
    {
        this.reviewList = reviewList;
    }

    public List<Certificate> getCertificateList() 
    {
        return certificateList;
    }

    public void setCertificateList(List<Certificate> certificateList) 
    {
        this.certificateList = certificateList;
    }

    public Long getId() 
    {
        return id;
    }

    public void setId(Long id) 
    {
        this.id = id;
    }

    public String getName() 
    {
        return name;
    }

    public void setName(String name) 
    {
        this.name = name;
    }

    public String getDescription() 
    {
        return description;
    }

    public void setDescription(String description) 
    {
        this.description = description;
    }

    public Float getPrice() 
    {
        return price;
    }

    public void setPrice(Float price) 
    {
        this.price = price;
    }

    public Float getConclusionPercentage() 
    {
        return conclusionPercentage;
    }

    public void setConclusionPercentage(Float conclusionPercentage) 
    {
        this.conclusionPercentage = conclusionPercentage;
    }
}