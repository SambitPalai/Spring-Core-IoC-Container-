package com.injection.dependencyInjection.forSetter;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.injection.dependencyInjection.forValue.Address;

@Component
public class Trainer {
	@Value("Om")
	String name;
	@Value("10000")
	int yoe;
	Address address;
	@Autowired
	public void setAddress(Address address) {
		this.address = address;
	}
	@Override
	public String toString() {
		return "Trainer [name=" + name + ", yoe=" + yoe + ", address=" + address + "]";
	}
}
