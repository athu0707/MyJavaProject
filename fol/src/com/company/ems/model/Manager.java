package com.company.ems.model;
import java.util.*;
public class Manager extends Employee  implements Promotable{
    private final List<Employee> team =  new ArrayList<>();
    public Manager(String name,String department , double baseSalary,Address address ){

        super(name,department,baseSalary,address);
       


    }
    public void addToTeam(Employee e) { team.add(e); }
    public List<Employee> getTeam()   { return team; }
    public double calculateSalary(){
        return   getBaseSalary()*1.20+1000*team.size();


    }
    public void  promote(double raisePercent){
        setBaseSalary(getBaseSalary()*(1+raisePercent/100));

    }
    public String getRole(){
        return "Manager";
        
    }
}