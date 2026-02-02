package com.setterandgetter;

public class Employee {
   private String employeeName ;
   private String employeePincode;
   private Company company;
   public String getEmployeeName() {
	return employeeName;
   }
   public void setEmployeeName(String employeeName) {
	this.employeeName = employeeName;
   }
   public String getEmployeePincode() {
	return employeePincode;
   }
   public void setEmployeePincode(String employeePincode) {
	this.employeePincode = employeePincode;
   }
   public Company getCompany() {
	return company;
   }
   public void setCompany(Company company) {
	this.company = company;
   }
   @Override
   public String toString() {
	return "Employee [employeeName=" + employeeName + ", employeePincode=" + employeePincode + ", company=" + company
			+ "]";
   }
   
   
   
   
}
