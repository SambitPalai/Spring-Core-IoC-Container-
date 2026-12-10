package com.beans;

import java.util.Random;

import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;

@Component
public class Test {

	@Bean
	public Random testcreateRandom() {
		System.out.println("This is test class executed");
		return new Random();
	}
}
