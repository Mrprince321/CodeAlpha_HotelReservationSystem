package com.codealpha.hotel;

import java.util.Scanner;

public class HotelReservationApp {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        HotelService hotelService = new HotelService();

        while (true) {
            System.out.println("\n=== Hotel Reservation System ===");
            System.out.println("1. View Available Rooms");
            System.out.println("2. Book Room");
            System.out.println("3. Cancel Reservation");
            System.out.println("4. View All Reservations");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");

            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    hotelService.showAvailableRooms();
                    break;

                case 2:
                    scanner.nextLine(); // clear buffer
                    System.out.print("Enter your name: ");
                    String name = scanner.nextLine();

                    System.out.print("Enter room ID to book: ");
                    int roomId = scanner.nextInt();

                    hotelService.bookRoom(name, roomId);
                    break;

                case 3:
                    System.out.print("Enter reservation ID to cancel: ");
                    int resId = scanner.nextInt();

                    hotelService.cancelReservation(resId);
                    break;

                case 4:
                    hotelService.showAllReservations();
                    break;

                case 5:
                    System.out.println("Thank you for using the system!");
                    scanner.close();
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
