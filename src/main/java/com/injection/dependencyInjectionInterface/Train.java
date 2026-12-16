package com.injection.dependencyInjectionInterface;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Train {
	
	@Autowired
	private Engine engine;
	
	public void switchOn() {
		engine.start();
	}

}
