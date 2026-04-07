package org.example.thuchanh_session3.model;

public class Employee {
    int id;
    String fullName;
    String department;
    double salary;

    public Employee(int id, String fullName, String department, double salary) {
        this.id = id;
        this.fullName = fullName;
        this.department = department;
        this.salary = salary;
    }

    public int getId() {
        return id;
    }

    public String getFullName() {
        return fullName;
    }

    public String getDepartment() {
        return department;
    }

    public double getSalary() {
        return salary;
    }
}
