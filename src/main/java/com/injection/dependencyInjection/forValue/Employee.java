package com.injection.dependencyInjection.forValue;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Employee {
	@Value("100")
	private int empID;
	@Value("Spiderman")
	private String name;
	// This helps to perform dependency injection
	// Dependency is Address object
	// Employee is dependent
	@Autowired
	private Address address;
	@Override
	public String toString() {
		return "Employee [empID=" + empID + ", name=" + name + ", address="+ address +"]";
	} 
}
