package com.smarttransport.controller;


import com.smarttransport.model.Route;
import com.smarttransport.service.RouteService;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

import org.springframework.ui.Model;

import org.springframework.web.bind.annotation.*;



@Controller
public class RouteController {



    @Autowired
    private RouteService routeService;






    // Open Route Form


    @GetMapping("/route")
    public String routePage(Model model){


        model.addAttribute(
                "route",
                new Route()
        );


        return "route";

    }





    // Save Route


    @PostMapping("/saveRoute")
    public String saveRoute(
            @ModelAttribute Route route){



        routeService.saveRoute(route);



        return "redirect:/routes";

    }






    // Route List


    @GetMapping("/routes")
    public String routeList(Model model){


        model.addAttribute(
                "routes",
                routeService.getAllRoutes()
        );


        return "route-list";

    }





    // Edit Route


    @GetMapping("/editRoute/{id}")
    public String editRoute(
            @PathVariable Long id,
            Model model){



        model.addAttribute(
                "route",
                routeService.getRouteById(id)
        );


        return "route";

    }







    // Delete Route


    @GetMapping("/deleteRoute/{id}")
    public String deleteRoute(
            @PathVariable Long id){



        routeService.deleteRoute(id);


        return "redirect:/routes";

    }



}