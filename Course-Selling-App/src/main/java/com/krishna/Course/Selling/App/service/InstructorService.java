package com.krishna.Course.Selling.App.service;

import com.krishna.Course.Selling.App.model.Instructor;
import com.krishna.Course.Selling.App.repo.InstructorRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InstructorService
{
    @Autowired
    private InstructorRepo repo;
    public List<Instructor> getAllInstructors()
    {
        return repo.findAll();
    }
}
