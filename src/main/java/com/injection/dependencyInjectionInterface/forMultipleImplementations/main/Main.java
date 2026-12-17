package com.injection.dependencyInjectionInterface.forMultipleImplementations.main;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.injection.dependencyInjectionInterface.forMultipleImplementations.Train;
import com.injection.dependencyInjectionInterface.forMultipleImplementations.config.Config;

public class Main {
	public static void main(String[] args) {
		AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(Config.class);
		Train train = context.getBean(Train.class);
		train.switchOn();
		context.close();
	}
}
