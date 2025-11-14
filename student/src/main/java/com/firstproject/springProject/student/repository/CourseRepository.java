package com.firstproject.springProject.student.repository;

import com.firstproject.springProject.student.entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CourseRepository extends JpaRepository<Course, Long> {

}
