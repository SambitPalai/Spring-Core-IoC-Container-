package com.beans;

import java.util.Random;

import org.springframework.context.annotation.Bean;

public class NotReachable {
	{
		System.out.println("Because it has no @Component annotation to reach it .");
	}
	
	@Bean
	public Random notReachablecreateRandom() {
		System.out.println("Random object created");
		return new Random();
	}
}
