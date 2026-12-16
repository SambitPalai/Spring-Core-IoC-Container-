package com.injection.dependencyInjection.forValue;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Address {
	@Value("734214")
	private int pin;
	@Value("BBSR")
	private String city;
	@Value("Under the tree")
	private String landmark;
	@Override
	public String toString() {
		return "Address [pin=" + pin + ", city=" + city + ", landmark=" + landmark + "]";
	}
}
