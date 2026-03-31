// File: src/main/java/com/library/config/H2ConsoleConfig.java

package com.library.config;

import jakarta.servlet.Servlet;
import org.springframework.boot.web.servlet.ServletRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class H2ConsoleConfig {

    @SuppressWarnings("unchecked")
    @Bean
    public ServletRegistrationBean h2Console() {
        try {
            // Try Jakarta version first (Spring Boot 4.x)
            Class<?> servletClass = Class.forName("org.h2.server.web.JakartaWebServlet");
            Object servlet = servletClass.getDeclaredConstructor().newInstance();

            ServletRegistrationBean registrationBean =
                    new ServletRegistrationBean((Servlet) servlet);
            registrationBean.addUrlMappings("/h2-console/*");
            return registrationBean;

        } catch (Exception e) {
            throw new RuntimeException("Could not register H2 Console: " + e.getMessage(), e);
        }
    }
}