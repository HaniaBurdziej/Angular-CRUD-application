package com.example.lab6_gateway;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class Lab6GatewayApplication {

    public static void main(String[] args) {
        SpringApplication.run(Lab6GatewayApplication.class, args);
    }

    @Bean
    public RouteLocator routes(RouteLocatorBuilder builder) {
        return builder.routes()
                .route("lab6_element", r -> r
                        .path("/categories/{id}/elements/**")
                        .uri("http://localhost:8082"))
                .route("lab6_category", r -> r
                        .path("/categories/**")
                        .uri("http://localhost:8081"))
                .build();
    }
}
