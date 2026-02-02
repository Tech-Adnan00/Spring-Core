
package com.setterandgetter;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
 public static void main(String[] args) {
	//ApplicationContext context = new ClassPathXmlApplicationContext("com/setterandgetter/config.xml");
	 ApplicationContext context = new AnnotationConfigApplicationContext(AppCfg.class);
	Employee bean = context.getBean("employee",Employee.class);
	System.out.println(bean);
}
}
