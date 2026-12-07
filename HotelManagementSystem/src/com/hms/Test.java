package com.hms;
import java.util.Scanner;
public class Test {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
        Hotel hotel = new Hotel();

        while (true) {
            System.out.println("**********************************");
            System.out.println("     HOTEL MANAGEMENT SYSTEM");
            System.out.println("**********************************");
            System.out.println("1. View Room");
            System.out.println("2. Book Room");
            System.out.println("3. Customer Details");
            System.out.println("4. Check In");
            System.out.println("5. Check Out");
            System.out.println("6. Cancel Booking");
            System.out.println("7. Exit");

            System.out.println("**********************************");

            System.out.print("Enter Your Choice: ");
            int choice = sc.nextInt();
            
            switch (choice) {

            case 1:
                hotel.viewRooms();
                break;

            case 2:
                hotel.bookRoom(sc);
                break;

            case 3:
                hotel.customerDetails();
                break;

            case 4:
                hotel.checkIn(sc);
                break;
           
            case 5:
               hotel.checkOut(sc);
                break;

            case 6:
               hotel.cancelBooking(sc);
                break;

            case 7:
                System.out.println("Thank You! Visit Again.");
                sc.close();
                return;

            default:
                System.out.println("Invalid Choice! Try Again.");
        }

	}

}
}
