package com.gym.management;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import java.lang.String; // Optional as java.lang is auto-imported

@SpringBootApplication
public class GymManagementApplication {
    public static void main(String[] args) {
        SpringApplication.run(GymManagementApplication.class, args);
    }
}