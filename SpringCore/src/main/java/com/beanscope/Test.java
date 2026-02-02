package com.beanscope;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Test {
	public static void main(String[] args) {
		
		ApplicationContext context = new ClassPathXmlApplicationContext("com/beanscope/config.xml");
		Office office = context.getBean("office",Office.class);
		System.out.println(office.hashCode());
		Office office1 = context.getBean("office" ,Office.class);
		System.out.println(office1.hashCode());
		
		
		
		
		
		Manager manager = context.getBean("manager", Manager.class);
		System.out.println(manager.hashCode());
		Manager manager2 = context.getBean("manager", Manager.class);
		System.out.println(manager2.hashCode());
		
		
	}

}
