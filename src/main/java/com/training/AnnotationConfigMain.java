package com.training;

import com.training.config.AppConfig;
import com.training.model.Student;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class AnnotationConfigMain {
    public static void main(String[] args) {
        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);

        System.out.println("=== Annotation Configuration ===");
        
        Student studentConstructor = context.getBean("studentConstructor", Student.class);
        System.out.println("Constructor Injection: " + studentConstructor);

        Student studentSetter = context.getBean("studentSetter", Student.class);
        System.out.println("Setter Injection: " + studentSetter);
    }
}
