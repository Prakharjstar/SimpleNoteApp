package com.Note.demoNoteapp;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.Note.demoNoteapp.Service.UserService;

@SpringBootApplication
public class DemoNoteappApplication {

	public static void main(String[] args) {
		SpringApplication.run(DemoNoteappApplication.class, args);
	}

	  @Bean
    CommandLineRunner run(UserService userService) {
        return args -> {
            try {
                userService.registerUser("admin", "admin123");
                System.out.println("Test user created: admin / admin123");
            } catch (Exception e) {
                System.out.println("User already exists");
            }
        };
    }

}
