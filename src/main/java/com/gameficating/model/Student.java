package com.gameficating.model;

import java.security.cert.Certificate;
import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "users")
public class Student extends User
{
    List<Course> coursesList;
    List<Review> reviewList;
    List<Certificate> certificateList;

    ShoppingCart shoppingCart;
}