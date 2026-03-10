package Employeeshiftmanager;

import java.util.ArrayList;
import java.util.Scanner;

public class EmployeeShiftManager {
	


	    static ArrayList<Employee> employees = new ArrayList<>();
	    static ArrayList<Shift> shifts = new ArrayList<>();

	    public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);

	        while (true) {

	            System.out.println("\n--- Employee Shift Manager ---");
	            System.out.println("1. Add Employee");
	            System.out.println("2. Assign Shift");
	            System.out.println("3. View Employees");
	            System.out.println("4. View Shifts");
	            System.out.println("5. Exit");

	            System.out.print("Enter choice: ");
	            int choice = sc.nextInt();

	            switch (choice) {

	                case 1:
	                    System.out.print("Enter Employee ID: ");
	                    int id = sc.nextInt();
	                    sc.nextLine();

	                    System.out.print("Enter Name: ");
	                    String name = sc.nextLine();

	                    System.out.print("Enter Department: ");
	                    String dept = sc.nextLine();

	                    employees.add(new Employee(id, name, dept));
	                    System.out.println("Employee Added!");
	                    break;

	                case 2:
	                    System.out.print("Enter Employee ID: ");
	                    int empId = sc.nextInt();
	                    sc.nextLine();

	                    System.out.print("Enter Shift (Morning/Evening/Night): ");
	                    String shift = sc.nextLine();

	                    System.out.print("Enter Date: ");
	                    String date = sc.nextLine();

	                    shifts.add(new Shift(empId, shift, date));
	                    System.out.println("Shift Assigned!");
	                    break;

	                case 3:
	                    for (Employee e : employees) {
	                        e.displayEmployee();
	                        System.out.println("----------------");
	                    }
	                    break;

	                case 4:
	                    for (Shift s : shifts) {
	                        s.displayShift();
	                        System.out.println("----------------");
	                    }
	                    break;

	                case 5:
	                    System.out.println("Exiting...");
	                    return;

	                default:
	                    System.out.println("Invalid Choice");
	            }
	        }
	    }
	}


