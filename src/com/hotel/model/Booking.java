package com.hotel.model;

import java.util.List;

public class Booking {
    private Customer customer;
    private List<Room> rooms;
    private int days;
    private double foodBill;
    private String bookingType; // ROOM / FOOD / BOTH

    public Booking(Customer customer, List<Room> rooms, int days, String bookingType) {
        this.customer=customer;
        this.rooms=rooms;
        this.days=days;
        this.bookingType=bookingType;
        this.foodBill=0;
    }

    public void addFoodBill(double amount) {
        foodBill += amount;
    }

    public double calculateTotalBill() {
        double roomTotal = 0;
        for (Room room : rooms) {
            roomTotal += room.getPrice()*days;
        }
        return roomTotal + foodBill;
    }

    public Customer getCustomer() {
        return customer;
    }

    public List<Room> getRooms() {
        return rooms;
    }

    public int getDays() {
        return days;
    }

    public double getFoodBill() {
        return foodBill;
    }
    
    public String getBookingType() {
        return bookingType;
    }
    
    public void setBookingType(String bookingType) {
        this.bookingType = bookingType;
    }
    
}