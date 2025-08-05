package com.bm.ejemplo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages = {"com.bm.ejemplo", "com.bm.ejemplo.controller"})
public class DemoMicroservice1Application {

    public static void main(String[] args) {
        SpringApplication.run(DemoMicroservice1Application.class, args);
    }
}
