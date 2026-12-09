package com.company.ems.model;

public class Developer extends  Employee implements Promotable{
    private int  overtimeHours;
    public Developer(String name,String department , double baseSalary, Address address ){
      
        super(name,department,baseSalary,address);
       
    }
    public void setOvertimeHours(int hours){
        if (hours<0) throw  new   IllegalArgumentException("Hours are not negative");
        this.overtimeHours =hours ;

            

        }

        public double calculateSalary(){

        return  getBaseSalary()+500*overtimeHours;

    }
    public void  promote( double raisePercent){
        setBaseSalary(getBaseSalary()*(1+ raisePercent/100));

    }
    public String getRole(){
        return "Developer";
        
    }
}