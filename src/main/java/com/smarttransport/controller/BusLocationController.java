package com.smarttransport.controller;

import com.smarttransport.model.Bus;
import com.smarttransport.model.BusLocation;
import com.smarttransport.service.BusLocationService;
import com.smarttransport.service.BusService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class BusLocationController {

    @Autowired
    private BusLocationService busLocationService;

    @Autowired
    private BusService busService;

    @GetMapping("/tracking")
    public String tracking(Model model) {

        model.addAttribute("location", new BusLocation());

        model.addAttribute("buses", busService.getAllBuses());

        model.addAttribute("locations", busLocationService.getAllLocations());

        return "tracking";
    }

    @PostMapping("/tracking/save")
    public String saveTracking(@ModelAttribute BusLocation location) {

        busLocationService.saveLocation(location);

        return "redirect:/tracking";
    }
}