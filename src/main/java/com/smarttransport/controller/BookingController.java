
package com.smarttransport.controller;


import com.smarttransport.model.Booking;
import com.smarttransport.repository.BusRepository;
import com.smarttransport.repository.RouteRepository;
import com.smarttransport.service.BookingService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class BookingController {

    private final BookingService bookingService;
    private final BusRepository busRepository;
    private final RouteRepository routeRepository;

    public BookingController(BookingService bookingService,
                             BusRepository busRepository,
                             RouteRepository routeRepository) {
        this.bookingService = bookingService;
        this.busRepository = busRepository;
        this.routeRepository = routeRepository;
    }

    // Display booking form
    @GetMapping("/booking")
    public String showBookingForm(Model model) {

        model.addAttribute("booking", new Booking());
        model.addAttribute("buses", busRepository.findAll());
        model.addAttribute("routes", routeRepository.findAll());

        return "booking";
    }

    // Save booking
    @PostMapping("/booking/save")
    public String saveBooking(
            @ModelAttribute("booking") Booking booking,
            @RequestParam Long busId,
            @RequestParam Long routeId) {

        bookingService.saveBooking(booking, busId, routeId);

        return "redirect:/booking-list";
    }

    // Display all bookings
    @GetMapping("/booking-list")
    public String showBookingList(Model model) {

        model.addAttribute("bookings",
                bookingService.getAllBookings());

        return "booking-list";
    }

    // View individual booking
    @GetMapping("/booking/{id}")
    public String viewBooking(@PathVariable Long id, Model model) {

        model.addAttribute("booking",
                bookingService.getBookingById(id));

        return "booking-details";
    }
}