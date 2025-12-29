package com.codealpha.hotel;

public class Reservation {

    private int reservationId;
    private String customerName;
    private Room room;
    private String status;

    public Reservation(int reservationId, String customerName, Room room) {
        this.reservationId = reservationId;
        this.customerName = customerName;
        this.room = room;
        this.status = "BOOKED";
    }

    public int getReservationId() {
        return reservationId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public Room getRoom() {
        return room;
    }

    public String getStatus() {
        return status;
    }

    public void cancelReservation() {
        status = "CANCELLED";
        room.freeRoom();
    }
}
