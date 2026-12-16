package com.injection.valueInjection;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class VariableValueInjection {
	@Value("Godzilla")
	private String name;
	@Value("Thermodynamics")
	private String subject;
	@Value("1231231")
	private int age;
	@Override
	public String toString() {
		return "VariableValueInjection: [name: "+name+" Subject: "+subject+" Age: "+age+"]";
	}
	
}
