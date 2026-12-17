package com.injection.dependencyInjectionInterface.forMultipleImplementations;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class Train {
	
	@Autowired
	@Qualifier("dieselEngine")
	private Engine engine;

	public void switchOn() {
		engine.start();
	}

}
