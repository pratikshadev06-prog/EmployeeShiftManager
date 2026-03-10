package Employeeshiftmanager;

public class Shift {
	
	

	    int employeeId;
	    String shiftTime;
	    String date;

	    Shift(int employeeId, String shiftTime, String date) {
	        this.employeeId = employeeId;
	        this.shiftTime = shiftTime;
	        this.date = date;
	    }

	    void displayShift() {
	        System.out.println("Employee ID: " + employeeId);
	        System.out.println("Shift: " + shiftTime);
	        System.out.println("Date: " + date);
	    }
	}



