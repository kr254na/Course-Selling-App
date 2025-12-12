package com.krishna.Course.Selling.App.controller;

import com.krishna.Course.Selling.App.model.Instructor;
import com.krishna.Course.Selling.App.service.InstructorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class InstructorController
{
    @Autowired
    private InstructorService service;
    @GetMapping("instructors")
    public List<Instructor> getAllInstructors()
    {
        return service.getAllInstructors();
    }
}
