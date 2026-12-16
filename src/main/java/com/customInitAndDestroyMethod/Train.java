package com.customInitAndDestroyMethod;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

@Component
public class Train {
	
	@Autowired
	private Engine engine;
	
	public void switchOn() {
		engine.start();
	}
	
	@PostConstruct //init()    
	public void checkObject() {
		if(engine != null) System.out.println("Train object is created");
	}
	
	@PreDestroy	//destroy()
	public void release() {
		System.out.println("All dependencies released");
	}

}
