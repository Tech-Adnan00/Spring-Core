package com.setterandgetter;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan(basePackages = "com.setterandgetter")
public class AppCfg {

    @Bean
    public Company company() {
        Company comp = new Company();
        comp.setCompanyName("Falcon Foods");
        comp.setCompanyAddress("Delhi");
        return comp;
    }

    @Bean
    public Employee employee() {
        Employee emp = new Employee();
        emp.setEmployeeName("Adnan");
        emp.setEmployeePincode("67328673");
        emp.setCompany(company()); 
        return emp;
    }
}
