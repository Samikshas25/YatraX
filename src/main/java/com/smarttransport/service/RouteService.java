package com.smarttransport.service;


import com.smarttransport.model.Route;
import com.smarttransport.repository.RouteRepository;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import java.util.List;



@Service
public class RouteService {



    @Autowired
    private RouteRepository routeRepository;




    // Save Route

    public Route saveRoute(Route route){


        if(route.getStatus()==null){

            route.setStatus("ACTIVE");

        }


        return routeRepository.save(route);

    }





    // Get All Routes


    public List<Route> getAllRoutes(){

        return routeRepository.findAll();

    }







    // Get Route By ID


    public Route getRouteById(Long id){


        return routeRepository
                .findById(id)
                .orElse(null);

    }






    // Update Route


    public Route updateRoute(Route route){

        return routeRepository.save(route);

    }





    // Delete Route


    public void deleteRoute(Long id){


        routeRepository.deleteById(id);

    }





    // Dashboard Count


    public long countRoutes(){


        return routeRepository.count();

    }


}