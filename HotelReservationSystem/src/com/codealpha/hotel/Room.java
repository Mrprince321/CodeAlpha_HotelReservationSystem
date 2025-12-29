package com.codealpha.hotel;

public class Room {

    private int roomId;
    private String roomType;
    private double price;
    private boolean available;

    public Room(int roomId, String roomType, double price) {
        this.roomId = roomId;
        this.roomType = roomType;
        this.price = price;
        this.available = true; // room is available by default
    }

    public int getRoomId() {
        return roomId;
    }

    public String getRoomType() {
        return roomType;
    }

    public double getPrice() {
        return price;
    }

    public boolean isAvailable() {
        return available;
    }

    public void bookRoom() {
        this.available = false;
    }

    public void freeRoom() {
        this.available = true;
    }
}
