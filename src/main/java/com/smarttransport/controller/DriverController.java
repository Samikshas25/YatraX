package com.smarttransport.controller;

import com.smarttransport.model.Driver;
import com.smarttransport.service.DriverService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class DriverController {

    @Autowired
    private DriverService driverService;

    @GetMapping("/driver")
    public String driverForm(Model model) {

        model.addAttribute("driver", new Driver());

        return "driver";
    }

    @PostMapping("/saveDriver")
    public String saveDriver(@ModelAttribute Driver driver) {

        driverService.saveDriver(driver);

        return "redirect:/drivers";
    }

    @GetMapping("/drivers")
    public String driverList(Model model) {

        model.addAttribute("drivers", driverService.getAllDrivers());

        return "driver-list";
    }

    @GetMapping("/deleteDriver/{id}")
    public String deleteDriver(@PathVariable Long id) {

        driverService.deleteDriver(id);

        return "redirect:/drivers";
    }
}