package com.injection.valueInjection;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class ConstructorValueInjection {
	
	private int id;
	private String watchName;
	private double price;
	
	public ConstructorValueInjection(@Value("100") int id, @Value("Rolex") String watchName, @Value("92121.35") double price ) {
		this.id = id;
		this.watchName = watchName;
		this.price = price;
	}
	
	@Override
	public String toString() {
		return "Constructor Value Injection [Id: "+id+", Watch: "+watchName+", Price: "+price+"]";
	}
	
}
