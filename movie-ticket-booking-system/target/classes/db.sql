CREATE DATABASE movie_booking;

USE movie_booking;

CREATE TABLE bookings(
    booking_id INT AUTO_INCREMENT PRIMARY KEY,
    seat_number INT UNIQUE,
    customer_name VARCHAR(50)
);