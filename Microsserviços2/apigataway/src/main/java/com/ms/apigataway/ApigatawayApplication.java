package com.ms.apigataway;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class ApigatawayApplication {

	public static void main(String[] args) {
		SpringApplication.run(ApigatawayApplication.class, args);
	}

	@Bean
	public RouteLocator Rerout(RouteLocatorBuilder Construtor){
		return Construtor.routes().route(p -> p.path("/users").uri("lb://user")).build();
    }
}

