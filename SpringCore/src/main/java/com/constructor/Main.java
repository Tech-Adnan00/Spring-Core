package com.constructor;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
	public static void main(String[] args) {
		//ApplicationContext context = new ClassPathXmlApplicationContext("com/constructor/config.xml");
		ApplicationContext context = new AnnotationConfigApplicationContext(AppConfigure.class);
		 Student bean = context.getBean(Student.class);
		 System.out.println(bean);
		
		
	}
}
