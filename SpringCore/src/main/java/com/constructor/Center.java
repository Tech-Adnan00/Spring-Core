package com.constructor;

public class Center {
  private String name ;
  private String address;
  private int pincode ;
  
  
  public Center(String name, String address, int pincode) {
	this.name = name;
	this.address = address;
	this.pincode = pincode;
  }


  public Center() {
	super();
	// TODO Auto-generated constructor stub
  }
  
  @Override
  public String toString() {
	return "Center [name=" + name + ", address=" + address + ", pincode=" + pincode + "]";
  }
  
  
  
}
