package com.tracker;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class StudentTrackerApplication {

    public static void main(String[] args) {
        SpringApplication.run(StudentTrackerApplication.class, args);
        System.out.println("\n-----------------------------------------------------------");
        System.out.println("Application is running! Click to open: http://localhost:8080");
        System.out.println("-----------------------------------------------------------\n");
    }

}
