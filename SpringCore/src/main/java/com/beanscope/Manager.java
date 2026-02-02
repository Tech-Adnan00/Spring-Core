package com.beanscope;

public class Manager {
	private String name ;
	private String sector;
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getSector() {
		return sector;
	}
	public void setSector(String sector) {
		this.sector = sector;
	}
	@Override
	public String toString() {
		return "Manager [name=" + name + ", sector=" + sector + "]";
	}
	
	
	

}
