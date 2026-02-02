package com.constructor;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@ComponentScan(basePackages = "com.constructor")
@Configuration
public class AppConfigure {
	@Bean
	public Student std() {
		return new Student("Adnan", 37863, cnt());
	}

	public Center cnt() {
		return new Center("Ajmat", "basti", 63843);
	}
}
