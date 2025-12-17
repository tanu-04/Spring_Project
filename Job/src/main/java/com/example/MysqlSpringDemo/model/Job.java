package com.example.MysqlSpringDemo.model;


import javax.persistence.Entity;
import javax.persistence.Id;

@Entity
public class Job {

    @Id
    private String id;
    private String title;
    private String location;
    private String employeeId;

    public Job() {}

    public Job(String id, String title, String location, String employeeId) {
        this.id = id;
        this.title = title;
        this.location = location;
        this.employeeId = employeeId;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(String employeeId) {
        this.employeeId = employeeId;
    }
}

