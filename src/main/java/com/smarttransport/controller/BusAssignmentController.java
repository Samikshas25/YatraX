package com.smarttransport.controller;

import com.smarttransport.model.BusAssignment;
import com.smarttransport.service.BusAssignmentService;
import com.smarttransport.service.BusService;
import com.smarttransport.service.DriverService;
import com.smarttransport.service.RouteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class BusAssignmentController {

    @Autowired
    private BusAssignmentService assignmentService;

    @Autowired
    private BusService busService;

    @Autowired
    private DriverService driverService;

    @Autowired
    private RouteService routeService;

    @GetMapping("/assignBus")
    public String assignPage(Model model) {

        model.addAttribute("assignment", new BusAssignment());

        model.addAttribute("buses", busService.getAllBuses());

        model.addAttribute("drivers", driverService.getAllDrivers());

        model.addAttribute("routes", routeService.getAllRoutes());

        return "assign-bus";
    }

    @PostMapping("/saveAssignment")
    public String save(@ModelAttribute BusAssignment assignment) {

        assignmentService.save(assignment);

        return "redirect:/assignments";
    }

    @GetMapping("/assignments")
    public String list(Model model) {

        model.addAttribute("assignments",
                assignmentService.getAll());

        return "assignment-list";
    }

    @GetMapping("/deleteAssignment/{id}")
    public String delete(@PathVariable Long id) {

        assignmentService.delete(id);

        return "redirect:/assignments";
    }

}