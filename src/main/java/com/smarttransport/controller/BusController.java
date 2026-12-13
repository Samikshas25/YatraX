
package com.smarttransport.controller;

import com.smarttransport.model.Bus;
import com.smarttransport.service.BusService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class BusController {

    private final BusService busService;

    public BusController(BusService busService) {
        this.busService = busService;
    }

    // Open Add Bus Form
    @GetMapping("/bus")
    public String busForm(Model model) {
        model.addAttribute("bus", new Bus());
        return "bus";
    }

    // Save Bus
    @PostMapping("/bus")
    public String saveBus(
            @ModelAttribute("bus") Bus bus,
            RedirectAttributes redirectAttributes) {

        try {
            busService.saveBus(bus);
            redirectAttributes.addFlashAttribute(
                    "success", "Bus added successfully!");
            return "redirect:/buses";
        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute(
                    "error", e.getMessage());
            return "redirect:/bus";
        }
    }

    // Display All Buses
    @GetMapping("/buses")
    public String listBuses(Model model) {
        model.addAttribute("buses", busService.getAllBuses());
        return "list";
    }

    // Open Edit Bus Form
    @GetMapping("/bus/edit/{id}")
    public String editBus(
            @PathVariable Long id,
            Model model) {

        model.addAttribute("bus", busService.getBusById(id));
        return "edit-bus";
    }

    // Update Bus
    @PostMapping("/bus/update/{id}")
    public String updateBus(
            @PathVariable Long id,
            @ModelAttribute("bus") Bus bus,
            RedirectAttributes redirectAttributes) {

        try {
            busService.updateBus(id, bus);
            redirectAttributes.addFlashAttribute(
                    "success", "Bus updated successfully!");
            return "redirect:/buses";
        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute(
                    "error", e.getMessage());
            return "redirect:/bus/edit/" + id;
        }
    }

    // Delete Bus
    @PostMapping("/bus/delete/{id}")
    public String deleteBus(
            @PathVariable Long id,
            RedirectAttributes redirectAttributes) {

        try {
            busService.deleteBus(id);
            redirectAttributes.addFlashAttribute(
                    "success", "Bus deleted successfully!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute(
                    "error",
                    "Unable to delete bus. It may have existing bookings.");
        }

        return "redirect:/buses";
    }
}