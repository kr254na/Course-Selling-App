package com.krishna.Course.Selling.App.service;

import com.krishna.Course.Selling.App.model.Course;
import com.krishna.Course.Selling.App.repo.CourseRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseService {
    @Autowired
    private CourseRepo repo;

    public List<Course> getAllCourses() {
        return repo.findAll();
    }

    public Course save(Course course)
    {
        return repo.save(course);
    }

    public void delete(int courseid)
    {
        repo.deleteById(courseid);
    }
}
