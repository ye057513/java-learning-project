package org.example.spring;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Component;

@Configuration
@ComponentScan("org.example.spring")
public class SpringDemo {
     public static void main(String[] args) {
     ApplicationContext applicationContext=new AnnotationConfigApplicationContext(SpringDemo.class);
     StudentController studentController=applicationContext.getBean(StudentController.class);
     studentController.report();
     }
}
