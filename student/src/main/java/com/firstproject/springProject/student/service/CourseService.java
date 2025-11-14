package com.firstproject.springProject.student.service;

import com.firstproject.springProject.student.entity.Course;
import com.firstproject.springProject.student.repository.CourseRepository;

import java.util.List;

public class CourseService {
    CourseRepository courseRepository;

    public CourseService(CourseRepository courseRepository){
        this.courseRepository = courseRepository;
    }

    public Course saveCourse(Course course){
        return courseRepository.save(course);
    }

    public Course getCourseById(Long id){
        return courseRepository.findById(id).orElse(null);
    }

    public List<Course> getAllCourses(){
        return courseRepository.findAll();
    }

    public void deleteCourseById(Long id){
        courseRepository.deleteById(id);
    }
}
