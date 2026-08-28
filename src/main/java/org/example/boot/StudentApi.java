package org.example.boot;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
@RestController
public class StudentApi {
    @GetMapping("/hello")
    public String hello() {
        return "Hello, Spring Boot!";
    }

    @GetMapping("/student/{id}")
    public String getStudent(@PathVariable int id) {
        return "学生ID: " + id;
    }

    @GetMapping("/student")
    public String getStudentByName(@RequestParam(defaultValue = "未知") String name) {
        return "学生姓名: " + name;
    }

}
