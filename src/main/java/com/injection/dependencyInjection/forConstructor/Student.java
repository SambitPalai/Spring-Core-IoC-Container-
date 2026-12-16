package com.injection.dependencyInjection.forConstructor;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.injection.dependencyInjection.forValue.Address;

@Component
public class Student {	
	@Value("100")
	private int sid;
	@Value("Sambit")
	private String name;
	@Value("Big Data")
	private String course;
	private Address address;
	// No need to apply @Autowired in Constructor Dependency Injection so you can use @RequiredArgsConstructor
	public Student(Address address) {
		this.address = address;
	}
	@Override
	public String toString() {
		return "Student [sid=" + sid + ", name=" + name + ", course=" + course + ", address=" + address + "]";
	}
}
