package com.workingWithPropertiesFile;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.config.IocConfiguration;

public class Main {
	public static void main(String[] args) {
		AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(IocConfiguration.class);
		MySchemaRetriver msc =  context.getBean(MySchemaRetriver.class);
		System.out.println(msc);
		context.close();
	}
}
