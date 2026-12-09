package com.company.ems.model;
public class Intern extends Employee{
    public Intern (String name, String department, double stipend, Address address){
        super(name, department,stipend,address);

    }

    public double calculateSalary(){
       return getBaseSalary();

    }
    public  String getRole(){
        return "Intern";
        
    }

}