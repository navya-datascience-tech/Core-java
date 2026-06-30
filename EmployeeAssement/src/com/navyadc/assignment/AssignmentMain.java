package com.navyadc.assignment;

import com.navyadc.assignment.employee.Developer;
import com.navyadc.assignment.employee.Manager;
import com.navyadc.assignment.utilitiess.EmployeeUtilities;

/**
 * Main class for Employee Assignment.
 */
public class AssignmentMain {

	 /**
    * Main method.
    */
	    public static void main(String[] args) {

	        // Create Manager object
	        Manager manager = new Manager("Navya", 101, 80000, 10);

	        // Create Developer object
	        Developer developer = new Developer("Rahul", 102, 60000, "Java");

	        // Display Manager Details
	        System.out.println("Manager Details");
	        EmployeeUtilities.displayEmployee(manager);
	        System.out.println("Team Size : " + manager.getTeamSize());

	        System.out.println();

	        // Display Developer Details
	        System.out.println("Developer Details");
	        EmployeeUtilities.displayEmployee(developer);
	        System.out.println("Programming Language : " + developer.getProgrammingLanguage());

	        // Update salary
	        EmployeeUtilities.updateSalary(manager, 90000);
	        EmployeeUtilities.updateSalary(developer, 70000);

	        System.out.println();

	        System.out.println("After Salary Update");

	        EmployeeUtilities.displayEmployee(manager);
	        EmployeeUtilities.displayEmployee(developer);
	    }
	}

