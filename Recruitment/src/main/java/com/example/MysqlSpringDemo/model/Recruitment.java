package com.example.MysqlSpringDemo.model;


import javax.persistence.Entity;
import javax.persistence.Id;

@Entity
public class Recruitment {

    @Id
    private String id;
    private String employeeId;
    private String status;
    private String interviewDate;

    public Recruitment() {}

    public Recruitment(String id, String employeeId, String status, String interviewDate) {
        this.id = id;
        this.employeeId = employeeId;
        this.status = status;
        this.interviewDate = interviewDate;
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

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getInterviewDate() {
        return interviewDate;
    }

    public void setInterviewDate(String interviewDate) {
        this.interviewDate = interviewDate;
    }
}
