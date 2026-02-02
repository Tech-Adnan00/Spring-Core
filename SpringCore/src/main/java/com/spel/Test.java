package com.spel;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.expression.Expression;
import org.springframework.expression.spel.standard.SpelExpressionParser;

public class Test {
  public static void main(String[] args) {
	ApplicationContext context = new ClassPathXmlApplicationContext("com/spel/config.xml");
	Demo demo = context.getBean("demo",Demo.class);
	System.out.println(demo);
	
	SpelExpressionParser temp = new SpelExpressionParser();
	Expression expression = temp.parseExpression("34+75");
	System.out.println(expression.getValue());
	
}
}
