package com.customInitAndDestroyMethod.config;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Lazy;

@Lazy
@Configuration
@ComponentScan(basePackages = "com.customInitAndDestroyMethod")
public class MyConfig {
}
