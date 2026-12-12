package com.understadingBeansCreation;

import java.util.Random;

import org.springframework.context.annotation.Bean;

public class NotReachable {
	{
		System.out.println("Because it has no @Component annotation to reach it .");
	}
	
	@Bean
	public Random createRandom() {
		System.out.println("NotReachable class | random object instantiated");
		return new Random();
	}
}
