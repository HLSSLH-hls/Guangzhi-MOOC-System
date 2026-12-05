package com.coursemgnsystem;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import tk.mybatis.spring.annotation.MapperScan;

@SpringBootApplication
@MapperScan("com.coursemgnsystem.dao")
public class CourseMgnSystemApplication {

    public static void main(String[] args) {
        SpringApplication.run(CourseMgnSystemApplication.class, args);
    }

}
