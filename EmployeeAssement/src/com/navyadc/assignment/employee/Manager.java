package com.navyadc.assignment.employee;

public class Manager extends Employee {

    // Additional attribute
    private int teamSize;

    // Constructor
    public Manager(String name, int employeeId, double salary, int teamSize) {
        super(name, employeeId, salary);
        this.teamSize = teamSize;
    }

    // Getter for teamSize
    public int getTeamSize() {
        return teamSize;
    }

    // Setter for teamSize
    public void setTeamSize(int teamSize) {
        this.teamSize = teamSize;
    }
}
 
