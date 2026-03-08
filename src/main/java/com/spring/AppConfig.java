package com.spring;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {

    @Bean
    public Student student() {

        Student s = new Student();

        s.setStudentId(102);
        s.setName("Sai");
        s.setCourse("AI");
        s.setYear(2);

        return s;
    }
}