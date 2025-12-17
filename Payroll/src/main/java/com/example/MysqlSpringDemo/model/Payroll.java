package com.example.MysqlSpringDemo.model;


import javax.persistence.Entity;
import javax.persistence.Id;

@Entity
public class Payroll {

    @Id
    private String id;
    private String employeeId;
    private double salary;
    private String payDate;

    public Payroll() {}

    public Payroll(String id, String employeeId, double salary, String payDate) {
        this.id = id;
        this.employeeId = employeeId;
        this.salary = salary;
        this.payDate = payDate;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(String employeeId) {
        this.employeeId = employeeId;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public String getPayDate() {
        return payDate;
    }

    public void setPayDate(String payDate) {
        this.payDate = payDate;
    }
}
