package com.smarttransport.controller;


import com.smarttransport.model.BusTracking;
import com.smarttransport.service.BusTrackingService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;

import org.springframework.web.bind.annotation.*;



@Controller
public class BusTrackingController {


    @Autowired
    private BusTrackingService service;



    @GetMapping("/live-tracking")
    public String trackingPage(Model model) {
        model.addAttribute(
                "tracking",
                new BusTracking()
        );

        return "tracking";
    }



    @PostMapping("/add-tracking")
    public String addTracking(
            @ModelAttribute BusTracking tracking){


        service.saveTracking(tracking);


        return "redirect:/tracking-list";
    }



    @GetMapping("/tracking-list")
    public String trackingList(Model model){


        model.addAttribute(
                "trackings",
                service.getAllTracking()
        );


        return "tracking-list";

    }

}