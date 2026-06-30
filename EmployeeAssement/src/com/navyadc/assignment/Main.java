package com.navyadc.assignment;

import com.navyadc.assignment.employee.Developer;
import com.navyadc.assignment.employee.Manager;
import com.navyadc.assignment.utilitiess.EmployeeUtilities;

public class Main {

	public static void main(String[] args) {

        // Create Manager object
        Manager manager = new Manager("Navya", 101, 80000, 10);

        // Create Developer object
        Developer developer = new Developer("Rahul", 102, 60000, "Java");

        System.out.println("Manager Details");
        EmployeeUtilities.displayEmployee(manager);
        System.out.println("Team Size : " + manager.getTeamSize());

        System.out.println();

        System.out.println("Developer Details");
        EmployeeUtilities.displayEmployee(developer);
        System.out.println("Programming Language : " + developer.getProgrammingLanguage());

        // Update values using setters
        manager.setSalary(90000);
        developer.setProgrammingLanguage("Python");

        System.out.println("\nAfter Updating");

        System.out.println("Updated Manager Salary : " + manager.getSalary());
        System.out.println("Updated Developer Language : " + developer.getProgrammingLanguage());
    }
}
	
