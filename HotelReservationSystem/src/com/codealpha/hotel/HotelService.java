package com.codealpha.hotel;

import java.util.ArrayList;
import java.util.List;

public class HotelService {

    private List<Room> rooms = new ArrayList<>();
    private List<Reservation> reservations = new ArrayList<>();
    private int reservationCounter = 1;

    public HotelService() {
        // Initialize some rooms
        rooms.add(new Room(101, "Standard", 2000));
        rooms.add(new Room(102, "Standard", 2000));
        rooms.add(new Room(201, "Deluxe", 3500));
        rooms.add(new Room(202, "Deluxe", 3500));
        rooms.add(new Room(301, "Suite", 5000));
    }

    public void showAvailableRooms() {
        System.out.println("\n--- Available Rooms ---");
        for (Room room : rooms) {
            if (room.isAvailable()) {
                System.out.println(
                    "Room ID: " + room.getRoomId() +
                    ", Type: " + room.getRoomType() +
                    ", Price: ₹" + room.getPrice()
                );
            }
        }
    }

    public Reservation bookRoom(String customerName, int roomId) {
        for (Room room : rooms) {
            if (room.getRoomId() == roomId && room.isAvailable()) {
                room.bookRoom();
                Reservation reservation =
                        new Reservation(reservationCounter++, customerName, room);
                reservations.add(reservation);

                System.out.println("Payment successful! Room booked.");
                return reservation;
            }
        }
        System.out.println("Room not available.");
        return null;
    }

    public void cancelReservation(int reservationId) {
        for (Reservation res : reservations) {
            if (res.getReservationId() == reservationId &&
                res.getStatus().equals("BOOKED")) {

                res.cancelReservation();
                System.out.println("Reservation cancelled successfully.");
                return;
            }
        }
        System.out.println("Reservation not found.");
    }

    public void showAllReservations() {
        System.out.println("\n--- Reservation Details ---");
        for (Reservation res : reservations) {
            System.out.println(
                "Reservation ID: " + res.getReservationId() +
                ", Name: " + res.getCustomerName() +
                ", Room: " + res.getRoom().getRoomId() +
                ", Status: " + res.getStatus()
            );
        }
    }
}
