package com.firstproject.springProject.student.entity;

import jakarta.persistence.*;

@Entity
public class Course {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long courseId;

    private String courseName;

    @ManyToOne
    @JoinColumn(name = "student_id", nullable = false)
    private Student student;

    public long getCopurseId() {
        return courseId;
    }

    public void setCopurseId(long copurseId) {
        this.courseId = copurseId;
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public Student getStudent() {
        return student;
    }

    public void setStudent(Student student) {
        this.student = student;
    }
}
