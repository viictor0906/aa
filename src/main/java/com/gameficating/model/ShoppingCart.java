package com.gameficating.model;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "shopping_cart")
public class ShoppingCart
{
    List<Course> coursesList;
    Float totalPrice;

    public List<Course> getCoursesList() 
    {
        return coursesList;
    }

    public void setCoursesList(List<Course> coursesList) 
    {
        this.coursesList = coursesList;
    }

    public Float getTotalPrice() 
    {
        return totalPrice;
    }

    public void setTotalPrice(Float totalPrice) 
    {
        this.totalPrice = totalPrice;
    }
}