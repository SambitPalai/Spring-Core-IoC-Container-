package com.injection.dependencyInjectionInterface.forMultipleImplementations;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Primary
@Component
public class ElectricEngine implements Engine{

	@Override
	public void start() {
		System.out.println("Electric engine is powering up");
	}
	
}
