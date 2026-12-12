package com.understadingBeansCreation.mainPackage;

import org.springframework.beans.factory.config.BeanDefinition;
import org.springframework.beans.factory.config.ConfigurableListableBeanFactory;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.config.IocConfiguration;

public class Main {
	public static void main(String[] args) {	
		AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(IocConfiguration.class);
	
//		System.out.println("----------------------------------");
//		System.out.println("ITERATES THROUGH ALL REGISTERED BEAN BLUEPRINTS AND INSTANTIATES EVERY BEAN (INCLUDING @Lazy ONES) TO RETURN LIVE OBJECTS.");
//		// 1. Get the total number of beans registered in the container
//		System.out.println("Total Beans: " + context.getBeanDefinitionCount()+'\n');
//		
//		// 2. Get and print every bean's name (ID)
//		String[] beanNames = context.getBeanDefinitionNames();
//		for (String name : beanNames) {
//		    System.out.println("Bean Name: " + name + " | Type: " + context.getBean(name).getClass().getSimpleName() +"\n");
//		}
//		System.out.println("----------------------------------");
		
//		System.out.println("----------------------------------");
//		System.out.println("IT SHOWS ONLY CREATED OBJECTS DOSENT INSTANTIATE NEW OBJECTS");
//		ConfigurableApplicationContext con = new AnnotationConfigApplicationContext(IocConfiguration.class);
//		ConfigurableListableBeanFactory factory = context.getBeanFactory();
//		
//		System.out.println("\nTotal Beans: " + con.getBeanDefinitionCount()+'\n');
//		for (String name : factory.getSingletonNames()) {
//		    Object existingObject = factory.getSingleton(name); // Pure map lookup, never instantiates
//		    
//		    if (existingObject != null) {
//		        System.out.println("Reference name: "+name + " -> " +"Type: "+ existingObject.getClass().getSimpleName());
//		    }
//		}
//		System.out.println("----------------------------------");
		
		System.out.println("----------------------------------");
		ConfigurableApplicationContext cont = new AnnotationConfigApplicationContext(IocConfiguration.class);
		ConfigurableListableBeanFactory fac = cont.getBeanFactory();
		System.out.println("IT SHOWS WHATS INSIDE BEAN DEFINITION MAP(ConcurrentHashMap) DOSENT INSTANTIATE ANY OBJECTS AT ALL IT SHOWS THE BLUEPRINT THAT WAS CREATED AT THE START ");
		System.out.println("\nTotal Beans: " + cont.getBeanDefinitionCount()+'\n');
		// Loops through every Key -> Value pair in beanDefinitionMap (zero instantiation)
		for (String key : cont.getBeanDefinitionNames()) {
		    BeanDefinition value = fac.getBeanDefinition(key);
		    System.out.println("KEY: " + key + "  |   VALUE: " + value);
		}
		System.out.println("----------------------------------");	
		
		context.close();
//		con.close();
 		cont.close();
		
 		
	}
}
