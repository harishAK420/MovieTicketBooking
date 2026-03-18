package com.movieticket.service;

import com.movieticket.dao.BookingDAO;
import com.movieticket.model.Booking;

public class BookingService {

    BookingDAO dao = new BookingDAO();

    int totalSeats = 20;
    boolean seats[] = new boolean[totalSeats];

    public void showSeats() {

        System.out.println("\nSeat Layout");

        for (int i = 0; i < totalSeats; i++) {

            if (dao.isSeatBooked(i + 1))
                System.out.print("[X] ");
            else
                System.out.print("[" + (i + 1) + "] ");
        }

        System.out.println();
    }

    public void bookSeat(int seatNumber, String name) {

        if (dao.isSeatBooked(seatNumber)) {
            System.out.println("Seat already booked.");
            return;
        }

        Booking booking = new Booking(seatNumber, name);

        dao.bookSeat(booking);
    }

    public void cancelSeat(int seatNumber) {

        dao.cancelBooking(seatNumber);
    }

    public void showBookedSeats() {

        dao.displayBookedSeats();
    }
}