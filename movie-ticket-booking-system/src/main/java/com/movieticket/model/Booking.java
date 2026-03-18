package com.movieticket.model;

public class Booking {

    private int bookingId;
    private int seatNumber;
    private String customerName;

    public Booking(int seatNumber, String customerName) {
        this.seatNumber = seatNumber;
        this.customerName = customerName;
    }

    public int getSeatNumber() {
        return seatNumber;
    }

    public String getCustomerName() {
        return customerName;
    }
}