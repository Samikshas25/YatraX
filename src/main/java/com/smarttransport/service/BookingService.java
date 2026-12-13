
package com.smarttransport.service;

import com.smarttransport.model.Booking;
import com.smarttransport.model.Bus;
import com.smarttransport.model.Route;

import com.smarttransport.repository.BookingRepository;
import com.smarttransport.repository.BusRepository;
import com.smarttransport.repository.RouteRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class BookingService {

    private final BookingRepository bookingRepository;
    private final BusRepository busRepository;
    private final RouteRepository routeRepository;

    public BookingService(BookingRepository bookingRepository,
                          BusRepository busRepository,
                          RouteRepository routeRepository) {

        this.bookingRepository = bookingRepository;
        this.busRepository = busRepository;
        this.routeRepository = routeRepository;
    }

    // Get all bookings
    public List<Booking> getAllBookings() {

        return bookingRepository.findAll();
    }

    // Get booking by ID
    public Booking getBookingById(Long id) {

        return bookingRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Booking not found with ID: " + id));
    }

    // Save booking
    @Transactional
    public Booking saveBooking(Booking booking,
                               Long busId,
                               Long routeId) {

        // Find bus
        Bus bus = busRepository.findById(busId)
                .orElseThrow(() ->
                        new RuntimeException("Bus not found"));

        // Find route
        Route route = routeRepository.findById(routeId)
                .orElseThrow(() ->
                        new RuntimeException("Route not found"));

        // Validate seats
        if (booking.getSeatsBooked() == null ||
                booking.getSeatsBooked() <= 0) {

            throw new RuntimeException("Please enter valid seats");
        }

        // Validate route fare
        if (route.getFare() == null || route.getFare() <= 0) {

            throw new RuntimeException("Invalid route fare");
        }

        // Connect bus and route
        booking.setBus(bus);
        booking.setRoute(route);

        // Calculate total fare
        double totalFare =
                route.getFare() * booking.getSeatsBooked();

        booking.setFare(totalFare);

        // Set default status
        booking.setPaymentStatus("PENDING");
        booking.setStatus("CONFIRMED");

        // Save booking
        return bookingRepository.save(booking);
    }
}