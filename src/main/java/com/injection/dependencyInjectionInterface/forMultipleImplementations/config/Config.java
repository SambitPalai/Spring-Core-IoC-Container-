package com.injection.dependencyInjectionInterface.forMultipleImplementations.config;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Lazy;

@Lazy
@Configuration
@ComponentScan(basePackages = "com.injection.dependencyInjectionInterface.forMultipleImplementations")
public class Config {
}
