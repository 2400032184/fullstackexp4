package com.training.config;

import com.training.model.Student;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {

    @Bean(name = "studentConstructor")
    public Student studentConstructor() {
        return new Student(201, "Alice Johnson", "C++", 1);
    }

    @Bean(name = "studentSetter")
    public Student studentSetter() {
        Student student = new Student();
        student.setStudentId(202);
        student.setName("Bob Wilson");
        student.setCourse("JavaScript");
        student.setYear(2);
        return student;
    }
}
