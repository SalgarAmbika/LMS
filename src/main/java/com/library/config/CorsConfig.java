//// File: src/main/java/com/library/config/CorsConfig.java
//
//package com.library.config;
//
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.web.servlet.config.annotation.CorsRegistry;
//import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
//
///*
// * CORS = Cross-Origin Resource Sharing
// *
// * PROBLEM:
// * - React runs on http://localhost:3000
// * - Spring Boot runs on http://localhost:8080
// * - Browser blocks requests between different origins (ports) by default
// *
// * SOLUTION:
// * This config tells Spring Boot: "Allow requests from React (port 3000)"
// */
//@Configuration
//public class CorsConfig {
//
//    @Bean
//    public WebMvcConfigurer corsConfigurer() {
//        return new WebMvcConfigurer() {
//            @Override
//            public void addCorsMappings(CorsRegistry registry) {
//                registry.addMapping("/api/**")           // For all /api/ URLs
//                        .allowedOrigins("http://localhost:3000")  // Allow React
//                        .allowedMethods("GET", "POST", "PUT", "DELETE") // Allow these HTTP methods
//                        .allowedHeaders("*")             // Allow all headers
//                        .allowCredentials(true);         // Allow cookies/auth
//            }
//        };
//    }
//}

// File: src/main/java/com/library/config/CorsConfig.java

package com.library.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class CorsConfig {

    @Bean
    public WebMvcConfigurer corsConfigurer() {
        return new WebMvcConfigurer() {
            @Override
            public void addCorsMappings(CorsRegistry registry) {
                registry.addMapping("/api/**")
                        .allowedOrigins("http://localhost:3000")
                        .allowedMethods("GET", "POST", "PUT", "DELETE")
                        .allowedHeaders("*")
                        .allowCredentials(true);
            }
        };
    }
}