package com.navyadc.assignment.utilitiess;

import com.navyadc.assignment.employee.Employee;

/**
 * Utility class for performing operations on Employee objects.
 */

public class EmployeeUtilities {
	// Method to display employee details
    public static void displayEmployee(Employee employee) {

        System.out.println("Employee Details");
        System.out.println("-------------------------");
        System.out.println("Name       : " + employee.getName());
        System.out.println("Employee ID: " + employee.getEmployeeId());
        System.out.println("Salary     : " + employee.getSalary());

}

public static void updateSalary(Employee employee, double salary) {

    employee.setSalary(salary);
}
}


