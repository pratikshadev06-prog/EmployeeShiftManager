package Employeeshiftmanager;

public class Employee {
	
	
	

	    int id;
	    String name;
	    String department;

	    Employee(int id, String name, String department) {
	        this.id = id;
	        this.name = name;
	        this.department = department;
	    }

	    void displayEmployee() {
	        System.out.println("Employee ID: " + id);
	        System.out.println("Name: " + name);
	        System.out.println("Department: " + department);
	    }
	}


