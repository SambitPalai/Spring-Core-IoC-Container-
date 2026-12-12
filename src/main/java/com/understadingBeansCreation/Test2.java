package com.understadingBeansCreation;

import java.util.Random;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

@Lazy
@Component("t2")
public class Test2 {

	{
		System.out.println("Test2 class | test2 object instatiated");
	}
	
	@Lazy
	@Bean("t2random")
	public Random createRandom() {
		System.out.println("Test2 class | random object instantiated ");
		return new Random();
	}
}

