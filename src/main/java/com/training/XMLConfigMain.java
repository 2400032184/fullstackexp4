package com.training;

import com.training.model.Student;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class XMLConfigMain {
    public static void main(String[] args) {
        ApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml");

        System.out.println("=== XML Configuration ===");
        
        Student studentConstructor = context.getBean("studentConstructor", Student.class);
        System.out.println("Constructor Injection: " + studentConstructor);

        Student studentSetter = context.getBean("studentSetter", Student.class);
        System.out.println("Setter Injection: " + studentSetter);
    }
}
