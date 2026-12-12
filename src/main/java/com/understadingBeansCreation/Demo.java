package com.understadingBeansCreation;

import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

@Lazy
@Component("d")
public class Demo {

	{
		System.out.println("Demo class | Demo object created");
	}
	
}
