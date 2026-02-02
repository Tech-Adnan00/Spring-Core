package com.springcollection;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {
	public static void main(String[] args) {
     ApplicationContext context = new ClassPathXmlApplicationContext("com/springcollection/config.xml");
     Employee bean = context.getBean("employee",Employee.class);
     System.out.println(bean);
	}
}
