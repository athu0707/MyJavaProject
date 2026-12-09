package com.company.ems;

import com.company.ems.model.*;
import com.company.ems.service.EmployeeService;
import java.util.Scanner;

// CONCEPT: Main does only input/output; logic lives in EmployeeService
public class Main {

    public static void main(String[] args) {
        EmployeeService service = new EmployeeService();
        Scanner sc = new Scanner(System.in);

        // sample data so you can see polymorphism immediately
        Manager m = new Manager("Asha", "Engineering", 80000, new Address("Pune", "MH"));
        Developer d = new Developer("Rohan", "Engineering", 50000, new Address("Mumbai", "MH"));
        Intern i = new Intern("Neha", "Engineering", 15000, null);
        m.addToTeam(d);
        m.addToTeam(i);
        service.add(m); service.add(d); service.add(i);

        System.out.println("Welcome to " + Employee.COMPANY + " Employee Management");

        while (true) {
            System.out.println("\n1. Add  2. View all  3. Remove  4. Promote  5. Total payroll  0. Exit");
            System.out.print("Choice: ");
            String choice = sc.nextLine().trim();

            try {
                switch (choice) {
                    case "1" -> addEmployee(service, sc);
                    case "2" -> {
                        for (Employee e : service.getAll()) System.out.println(e);   // POLYMORPHISM: toString/role/pay differ
                        System.out.println("Total employees created: " + Employee.getCount()); // static
                    }
                    case "3" -> {
                        System.out.print("Employee id: ");
                        System.out.println(service.remove(Integer.parseInt(sc.nextLine())) ? "Removed." : "Not found.");
                    }
                    case "4" -> {
                        System.out.print("Employee id: ");
                        int id = Integer.parseInt(sc.nextLine());
                        System.out.print("Raise %: ");
                        double pct = Double.parseDouble(sc.nextLine());
                        System.out.println(service.promote(id, pct) ? "Promoted." : "Not found or not promotable.");
                    }
                    case "5" -> System.out.printf("Total payroll: %.2f%n", service.totalPayroll());
                    case "0" -> { System.out.println("Bye!"); return; }
                    default -> System.out.println("Invalid choice.");
                }
            } catch (IllegalArgumentException ex) {   // catches validation errors + number format errors
                System.out.println("Error: " + ex.getMessage());
            }
        }
    }

    private static void addEmployee(EmployeeService service, Scanner sc) {
        System.out.print("Type (1=Manager 2=Developer 3=Intern): ");
        String type = sc.nextLine().trim();
        System.out.print("Name: ");       String name = sc.nextLine();
        System.out.print("Department: "); String dept = sc.nextLine();
        System.out.print("Base salary: "); double sal = Double.parseDouble(sc.nextLine());
        System.out.print("City: ");       String city = sc.nextLine();
        Address a = new Address(city, "MH");

        Employee e;   // POLYMORPHISM: parent reference, child object
        switch (type) {
            case "1" -> e = new Manager(name, dept, sal, a);
            case "2" -> e = new Developer(name, dept, sal, a);
            case "3" -> e = new Intern(name, dept, sal, a);
            default -> { System.out.println("Invalid type."); return; }
        }
        service.add(e);
        System.out.println("Added: " + e);
    }
}
