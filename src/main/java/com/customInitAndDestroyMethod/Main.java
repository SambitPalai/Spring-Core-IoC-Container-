package com.customInitAndDestroyMethod;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import com.config.IocConfiguration;
import com.customInitAndDestroyMethod.config.MyConfig;

public class Main {
	public static void main(String[] args) {
		AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(MyConfig.class);
		Train train = context.getBean(Train.class);
		train.switchOn();
		context.close();
	}
}
