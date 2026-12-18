package com.campusfix;

import com.campusfix.service.CampusService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class CampusFixApplication {
    public static void main(String[] args) {
        SpringApplication.run(CampusFixApplication.class, args);
    }

    @Bean
    CommandLineRunner firstStaff(CampusService service,
                                 @Value("${campusfix.staff-password}") String password) {
        return args -> service.createStaff(password);
    }
}
