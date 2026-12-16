package com.injection.dependencyInjectionInterface;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.config.IocConfiguration;

public class Main {
	public static void main(String[] args) {
		AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(IocConfiguration.class);
		Train train = context.getBean(Train.class);
		train.switchOn();
		context.close();
	}
}
