package com.springcollection;

import java.util.List;
import java.util.Map;
import java.util.Set;

public class Employee {
	
	private Set<Integer> emp_id;
	private List<String> emp_name;
	private Map<Integer, String> emp_address;

	

	public Set<Integer> getEmp_id() {
		return emp_id;
	}

	public void setEmp_id(Set<Integer> emp_id) {
		this.emp_id = emp_id;
	}

	public List<String> getEmp_name() {
		return emp_name;
	}

	public void setEmp_name(List<String> emp_name) {
		this.emp_name = emp_name;
	}

	public Map<Integer, String> getEmp_address() {
		return emp_address;
	}

	public void setEmp_address(Map<Integer, String> emp_address) {
		this.emp_address = emp_address;
	}

	public Employee(Set<Integer> emp_Id, List<String> emp_name, Map<Integer, String> emp_address) {
		super();
		this.emp_id = emp_Id;
		this.emp_name = emp_name;
		this.emp_address = emp_address;
	}

	public Employee() {
		super();
		// TODO Auto-generated constructor stub
	}

	@Override
	public String toString() {
		return "Employee [emp_Id=" + emp_id + ", emp_name=" + emp_name + ", emp_address=" + emp_address + "]";
	}

}
