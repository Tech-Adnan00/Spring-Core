
package com.stereotype;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Test {
	
	public static void main(String[] args) {
	ApplicationContext context = new ClassPathXmlApplicationContext("com/stereotype/config.xml");
	Student student = context.getBean("student",Student.class);
	System.out.println(student);
	System.out.println(student.getAddress());
	System.out.println(student.getAddress().getClass().getName());
	
	
	  /* checking bean scpe */
	
		/*
		 * System.out.println(student.hashCode());
		 * 
		 * Student student2 = context.getBean("student",Student.class);
		 * System.out.println(student2.hashCode());
		 */
	}
	
}