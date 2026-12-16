package com.injection.dependencyInjectionInterface;

import org.springframework.stereotype.Component;

@Component
public class DieselEngine implements Engine{

	@Override
	public void start() {
		System.out.println("Engine Screams");
	}
	
}
