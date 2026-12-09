package com.company.ems.service;

import com.company.ems.model.Employee;
import com.company.ems.model.Promotable;
import java.util.ArrayList;
import java.util.List;

// CONCEPT: SEPARATION OF RESPONSIBILITIES (business logic only, no Scanner/printing)
public class EmployeeService {

    private final List<Employee> employees = new ArrayList<>();

    public void add(Employee e) { employees.add(e); }

    public List<Employee> getAll() { return employees; }

    public Employee findById(int id) {
        for (Employee e : employees)
            if (e.getId() == id) return e;
        return null;
    }

    public boolean remove(int id) {
        Employee e = findById(id);
        return e != null && employees.remove(e);
    }

    // CONCEPT: POLYMORPHISM (each Employee computes pay its own way)
    public double totalPayroll() {
        double total = 0;
        for (Employee e : employees)
            total += e.calculateSalary();
        return total;
    }

    // CONCEPT: instanceof + INTERFACE type used as a reference
    public boolean promote(int id, double percent) {
        Employee e = findById(id);
        if (e instanceof Promotable p) {
            p.promote(percent);
            return true;
        }
        return false;   // not found, or Intern (not Promotable)
    }
}
