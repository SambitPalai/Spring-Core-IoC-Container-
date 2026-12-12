package com.valueInjectionCodes.mainPackage;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.stereotype.Component;

import com.config.IocConfiguration;
import com.valueInjectionCodes.ConstructorValueInjection;
import com.valueInjectionCodes.SetterValueInjection;
import com.valueInjectionCodes.VariableValueInjection;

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
