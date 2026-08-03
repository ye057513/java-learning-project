package org.example;

import java.io.Serializable;
import java.io.*;

public class Person implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;
    private String name;
    private int age;
    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }
    public void setName(String name) {
        this.name = name;
    }
    public void setAge(int age) {
        this.age = age;
    }
    public String getName() {
        return name;
    }
    public int getAge() {
        return age;
    }
    public void introduce() {
        System.out.println("你好，我是"+name+"，我今年"+age+"岁");
    }
}
