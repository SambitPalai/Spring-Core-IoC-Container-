package com.config;

import java.util.Random;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Lazy;
import org.springframework.context.annotation.PropertySource;

@Lazy
@Configuration
@ComponentScan(basePackages = "com")
@PropertySource("classpath:SchemaConfig.properties")
public class IocConfiguration {
	
	@Lazy
	@Bean("cRandom")
	public Random createRandom() {
		System.out.println("Ioc Config class | random object instatiated");
		return new Random();
	}
	
}
