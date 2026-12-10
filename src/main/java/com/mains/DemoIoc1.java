package com.mains;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.config.IocConfiguration;

public class DemoIoc1 {
	public static void main(String[] args) {
		AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(IocConfiguration.class);
		context.close();
	}
}
