package com.hms;

public class Room {
	int roomNumber;
    String roomType;
    double price;
    String availability;
        public Room(int roomNumber, String roomType, double price, String availability) {
	    this.roomNumber = roomNumber;
		this.roomType = roomType;
		this.price = price;
		this.availability = availability;
	}

      public void displayRoom() {

        System.out.println("Room Number: " + roomNumber);
        System.out.println("Room Type: " + roomType);
        System.out.println("Price: Rs." + price);
        System.out.println("Availability: " + availability);

        System.out.println("********************************");
    }
}



