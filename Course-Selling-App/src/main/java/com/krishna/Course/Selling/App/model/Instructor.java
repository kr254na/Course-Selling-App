package com.krishna.Course.Selling.App.model;

import jakarta.persistence.*;

@Entity
public class Instructor
{
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int instructor_id;
    private String name;
    public int getInstructor_id() {
        return instructor_id;
    }
    public void setInstructor_id(int instructor_id) {
        this.instructor_id = instructor_id;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
}
