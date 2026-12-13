package com.smarttransport.controller;

import com.smarttransport.model.User;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import com.smarttransport.service.UserService;
import com.smarttransport.service.BusService;
import com.smarttransport.service.DriverService;
import com.smarttransport.service.RouteService;
import com.smarttransport.service.BookingService;
import com.smarttransport.service.FeedbackService;

@Controller
public class UserController {

    @Autowired
    private BusService busService;

    @Autowired
    private DriverService driverService;

    @Autowired
    private RouteService routeService;

    @Autowired
    private BookingService bookingService;

    @Autowired
    private FeedbackService feedbackService;

    @Autowired
    private UserService userService;

    @GetMapping("/")
    public String home() {
        return "index";
    }

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @GetMapping("/register")
    public String register(Model model) {
        model.addAttribute("user", new User());
        return "register";
    }

    @PostMapping("/register")
    public String registerUser(@ModelAttribute User user) {

        System.out.println(user.getName());
        System.out.println(user.getEmail());


        userService.registerUser(user);

        return "redirect:/login";
    }
    @GetMapping("/dashboard")
    public String dashboard(Model model) {

        model.addAttribute("totalBuses", busService.getAllBuses().size());

        model.addAttribute("totalDrivers", driverService.getAllDrivers().size());

        model.addAttribute("totalRoutes", routeService.getAllRoutes().size());

        model.addAttribute("totalBookings", bookingService.getAllBookings().size());

        model.addAttribute("totalFeedback", feedbackService.getAllFeedback().size());

        return "dashboard";
    }
}