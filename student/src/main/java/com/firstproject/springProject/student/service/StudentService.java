package com.firstproject.springProject.student.service;

import com.firstproject.springProject.student.entity.Student;
import com.firstproject.springProject.student.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository){
        this.studentRepository = studentRepository;
    }

    public Student saveStudent(Student student){
        return studentRepository.save(student);
    }

    public Student getStudentById(Long Id){
        return studentRepository.findById(Id).orElse(null);
    }

    public List<Student> getAllStudents(){
        return studentRepository.findAll();
    }

    public void deleteStudentById(Long Id){
        studentRepository.deleteById(Id);
    }


}
