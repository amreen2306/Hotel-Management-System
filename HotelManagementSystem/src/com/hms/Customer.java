package com.hms;

public class Customer {
	 String customerName;
	    String phoneNumber;
	    int roomNumber;
	    int numberOfDays;
		public Customer(String customerName, String phoneNumber, int roomNumber, int numberOfDays) {
			super();
			this.customerName = customerName;
			this.phoneNumber = phoneNumber;
			this.roomNumber = roomNumber;
			this.numberOfDays = numberOfDays;
		}
		public void displayCustomer() {

	        System.out.println("Customer Name: " + customerName);
	        System.out.println("Phone Number: " + phoneNumber);
	        System.out.println("Room Number: " + roomNumber);
	        System.out.println("Number of Days: " + numberOfDays);

	        System.out.println("*******************************");
	    }
	    

}
