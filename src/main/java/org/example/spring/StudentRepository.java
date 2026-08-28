package org.example.spring;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class StudentRepository {
    private final List<Student> students = new ArrayList<>();
    public StudentRepository() {
        students.add(new Student("张三", 90));
        students.add(new Student("李四", 75));
        students.add(new Student("王五", 60));
    }
    public List<Student> findAll() {
        return students;
    }
}
