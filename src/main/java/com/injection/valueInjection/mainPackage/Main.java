package com.injection.valueInjection.mainPackage;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.stereotype.Component;

import com.config.IocConfiguration;
import com.injection.valueInjection.ConstructorValueInjection;
import com.injection.valueInjection.SetterValueInjection;
import com.injection.valueInjection.VariableValueInjection;

@Component
public class Main {
	public static void main(String[] args) {
		AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(IocConfiguration.class);
		SetterValueInjection svi = context.getBean(SetterValueInjection.class);
		ConstructorValueInjection cvi = context.getBean(ConstructorValueInjection.class);
		VariableValueInjection vvi = context.getBean(VariableValueInjection.class);
		System.out.println(svi);
		System.out.println(cvi);
		System.out.println(vvi);
		context.close();
	}
}
