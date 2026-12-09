package com.company.ems.model;

import com.company.ems.util.IdGenerator;

public abstract class Employee implements Payable {

    public static final String COMPANY = "TechCorp";
    private static int count = 0;

    private final int id;
    private String name;
    private String department;
    private double baseSalary;
    private Address address;

    public Employee(String name, String department, double baseSalary, Address address) {
        this.id = IdGenerator.next();
        setName(name);
        setDepartment(department);
        setBaseSalary(baseSalary);
        this.address = address;
        count++;
    }

    public Employee(String name, String department, double baseSalary) {
        this(name, department, baseSalary, null);
    }

    public abstract double calculateSalary();

    @Override
    public double getPay() {
        return calculateSalary();
    }

    public static int getCount() { return count; }

    public int getId()            { return id; }
    public String getName()       { return name; }
    public String getDepartment() { return department; }
    public double getBaseSalary() { return baseSalary; }
    public Address getAddress()   { return address; }

    public void setName(String name) {
        if (name == null || name.isBlank())
            throw new IllegalArgumentException("Name cannot be empty");
        this.name = name;
    }

    public void setDepartment(String department) {
        if (department == null || department.isBlank())
            throw new IllegalArgumentException("Department cannot be empty");
        this.department = department;
    }

    public void setBaseSalary(double baseSalary) {
        if (baseSalary < 0)
            throw new IllegalArgumentException("Salary cannot be negative");
        this.baseSalary = baseSalary;
    }

    public void setAddress(Address address) {
        this.address = address;
    }

    public String getRole() { return "Employee"; }

    @Override
    public String toString() {
        return String.format("[%d] %-10s | %-9s | %-12s | Pay: %.2f | %s",
                id, name, getRole(), department, calculateSalary(),
                address == null ? "No address" : address);
    }
}