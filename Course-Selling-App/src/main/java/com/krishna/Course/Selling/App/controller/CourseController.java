package com.krishna.Course.Selling.App.controller;

import com.krishna.Course.Selling.App.model.Course;
import com.krishna.Course.Selling.App.service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
public class CourseController
{
    @Autowired
    private CourseService service;
    @GetMapping("courses")
    public List<Course> getAllCourses()
    {
        return service.getAllCourses();
    }
    @PostMapping("courses")
    public Course addCourse(@RequestBody Course course)
    {
        return service.save(course);
    }
    @PutMapping("courses/{id}")
    public void updateCourse(@PathVariable int id,@RequestBody Course course)
    {
        course.setCourse_id(id);
        service.save(course);
    }
    @DeleteMapping("courses/{id}")
    public void deleteCourse(@PathVariable("id") int courseid)
    {
        service.delete(courseid);
    }
}
