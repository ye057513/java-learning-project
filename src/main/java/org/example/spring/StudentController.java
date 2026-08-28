package org.example.spring;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component("springStudentController")
public class StudentController {
    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }
    public void report() {
        System.out.println("通过的学生有："+studentService.getPassedStudents());
        System.out.println("平均成绩为："+studentService.getAverageScore());
    }
}
