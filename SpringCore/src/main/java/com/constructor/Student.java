package com.constructor;

public class Student
{
	private String name ;
	private int pincode ;
	private Center center;
	
	public Student() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Student(String name, int pincode, Center cenetr) {
		super();
		this.name = name;
		this.pincode = pincode;
		this.center = cenetr;
	}

	@Override
	public String toString() {
		return "Student [name=" + name + ", pincode=" + pincode + ", center=" + center + "]";
	}
	
	
	
	
   
}

