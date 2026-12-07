package com.hms;
import java.util.ArrayList;
import java.util.Scanner;
public class Hotel {

    ArrayList<Room> rooms = new ArrayList<>();
    ArrayList<Customer> customers = new ArrayList<>();

   public Hotel() {
        rooms.add(new Room(101, "Single", 1000, "Available"));
        rooms.add(new Room(102, "Double", 2000, "Available"));
        rooms.add(new Room(103, "Deluxe", 3000, "Available"));
        rooms.add(new Room(104, "Single", 1000, "Available"));
        rooms.add(new Room(105, "Double", 2000, "Available"));
    }
    // view rooms
    public void viewRooms() {
      System.out.println("****************ROOM DETAILS***************");
       for (Room r : rooms) {
            r.displayRoom();
        }
    }
        
    public void bookRoom(Scanner sc) {
    	System.out.println("*************BOOK ROOM********************");
        System.out.print("Enter Room Number: ");
        int number = sc.nextInt();
        sc.nextLine();
        Room selectedRoom = null;
        for (Room r : rooms) {
             if (r.roomNumber == number) {
                selectedRoom = r;
                break;
            }
        }
        if (selectedRoom == null) {
            System.out.println("Room Not Found!");
            return;
        }
        if (selectedRoom.availability.equals("Booked")) {
            System.out.println("Room Already Booked!");
            return;
        }
        System.out.print("Enter Customer Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Phone Number: ");
        String phone = sc.nextLine();

        System.out.print("Enter Number of Days: ");
        int days = sc.nextInt();

        if (days <= 0) {
            System.out.println("Invalid Number of Days!");
            return;
        }
        
          Customer c = new Customer( name, phone, number, days );
          customers.add(c);
          selectedRoom.availability = "Booked";
          System.out.println("Room Booked Successfully!");
        }
    
    public void customerDetails() {
    System.out.println("*******************CUSTOMER DETAILS*********************");
         if (customers.isEmpty()) {
           System.out.println("No Customer Records Found!");
              } else {

            for (Customer c : customers) {

                c.displayCustomer();
 }
 }
}
    
    public void checkIn(Scanner sc) {
        System.out.println("********************CHECK IN************************");
        System.out.print("Enter Room Number: ");
        int number = sc.nextInt();

        for (Room r : rooms) {
             if (r.roomNumber == number) {
                 if (r.availability.equals("Booked")) {
                	 System.out.println("Customer Checked In Successfully!");
                   } else {
                     System.out.println("Room Is Not Booked!");
                }
       return;
            }
        }

        System.out.println("Room Not Found!");
    }

public void checkOut(Scanner sc) {

    System.out.println("******************CHECK OUT*************************");

    System.out.print("Enter Room Number: ");
    int number = sc.nextInt();

    for (Room r : rooms) {

        if (r.roomNumber == number) {

            if (r.availability.equals("Booked")) {

                r.availability = "Available";

                System.out.println("Customer Checked Out Successfully!");
                System.out.println("Room is now Available.");

            } else {

                System.out.println("Room is not booked!");
            }

            return;
        }
    }

    System.out.println("Room Not Found!");
}


public void cancelBooking(Scanner sc) {

    System.out.println("***********************CANCEL BOOKING***********************");

    System.out.print("Enter Room Number: ");
    int number = sc.nextInt();

    for (Room r : rooms) {

        if (r.roomNumber == number) {

            if (r.availability.equals("Booked")) {

                r.availability = "Available";

                for (int i = 0; i < customers.size(); i++) {

                    if (customers.get(i).roomNumber == number) {
                        customers.remove(i);
                        break;
                    }
                }

                System.out.println("Booking Cancelled Successfully!");

            } else {

                System.out.println("No Booking Found!");
            }

            return;
        }
    }

    System.out.println("Room Not Found!");
}
}
 
    

   
   
    
    




