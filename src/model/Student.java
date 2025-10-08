package model;

import java.io.Serializable;

public class Student implements Serializable {
    private String rollNumber;
    private String department;

    public Student(String rollNumber, String department) {
        this.rollNumber = rollNumber;
        this.department = department;
    }

    // Getters and Setters
    public String getRollNumber() {
        return rollNumber;
    }

    public void setRollNumber(String rollNumber) {
        this.rollNumber = rollNumber;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    @Override
    public String toString() {
        return rollNumber + " (" + department + ")";
    }
}
