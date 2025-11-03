package com.dna.manage_employees;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class ManageEmployeesApplication {

    public static void main(String[] args) {
        SpringApplication.run(ManageEmployeesApplication.class, args);
    }

}
