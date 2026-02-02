package com.standalonecollection;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.constructor.Main;

public class Test {
 public static void main(String[] args) {
    ApplicationContext context = new ClassPathXmlApplicationContext("com/standalonecollection/config.xml");
    Person person = context.getBean("person1",Person.class);
    System.out.println(person);
    System.out.println(person.getFriends().getClass().getName());
    System.out.println("-----------------------------------------------------------------------");
    System.out.println(person.getFeesstructure());
    System.out.println(person.getFeesstructure().getClass().getName());
}
}
