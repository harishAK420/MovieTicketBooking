package com.movieticket;

import com.movieticket.service.BookingService;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        BookingService service = new BookingService();

        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n==== Movie Ticket Booking System ====");
            System.out.println("1. Show Seats");
            System.out.println("2. Book Seat");
            System.out.println("3. Cancel Booking");
            System.out.println("4. Display Booked Seats");
            System.out.println("5. Exit");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    service.showSeats();
                    break;

                case 2:
                    System.out.println("Enter Seat Number:");
                    int seat = sc.nextInt();
                    sc.nextLine();

                    System.out.println("Enter Customer Name:");
                    String name = sc.nextLine();

                    service.bookSeat(seat, name);
                    break;

                case 3:
                    System.out.println("Enter Seat Number:");
                    int cancelSeat = sc.nextInt();
                    service.cancelSeat(cancelSeat);
                    break;

                case 4:
                    service.showBookedSeats();
                    break;

                case 5:
                    System.exit(0);
            }
        }
    }
}