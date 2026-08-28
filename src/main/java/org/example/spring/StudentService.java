package org.example.spring;
import org.example.mbp.StudentEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service("springStudentService")
public class StudentService {
    private final StudentRepository studentRepository;
    @Autowired
    public StudentService(final StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public List<Student> getPassedStudents() {
        return studentRepository.findAll().stream().filter(student -> student.getScore() >= 60).collect(Collectors.toList());
    }
    public double getAverageScore() {
        return studentRepository.findAll().stream().mapToInt(Student::getScore).average().orElse(0.0d);
    }

    public List<Student> findAll() {
        return studentRepository.findAll();
    }



}

