package com.understadingBeansCreation;

import java.util.Random;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

@Lazy
@Component("t1")
public class Test1 {

	{
		System.out.println("Test1 class | test1 object instatiated");
	}
	
	@Lazy
	@Bean("t1random")	
	public Random createRandom() {
		System.out.println("Test1 class | random object instantiated ");
		return new Random();
	}
}
