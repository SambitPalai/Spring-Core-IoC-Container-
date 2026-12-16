package com.injection.dependencyInjection.mainPackage;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.config.IocConfiguration;
import com.injection.dependencyInjection.forConstructor.Student;
import com.injection.dependencyInjection.forSetter.Trainer;
import com.injection.dependencyInjection.forValue.Employee;

public class Main {
	public static void main(String[] args) {
		AnnotationConfigApplicationContext con = new AnnotationConfigApplicationContext(IocConfiguration.class);
		Employee emp = con.getBean(Employee.class);	
		Trainer t = con.getBean(Trainer.class);
		Student s = con.getBean(Student.class);
		System.out.println(emp);
		System.out.println(t);
		System.out.println(s);
	}
}
