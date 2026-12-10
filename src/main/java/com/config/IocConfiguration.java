package com.config;

import java.util.Random;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan(basePackages = "com")
public class IocConfiguration {
	 
	@Bean
	public Random createRandom() {
		System.out.println("Random object created");
		return new Random();
	}
	
}
