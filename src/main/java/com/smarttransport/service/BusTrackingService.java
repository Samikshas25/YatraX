package com.smarttransport.service;


import com.smarttransport.model.BusTracking;
import com.smarttransport.repository.BusTrackingRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class BusTrackingService {


    @Autowired
    private BusTrackingRepository repository;



    public BusTracking saveTracking(BusTracking tracking){

        return repository.save(tracking);

    }



    public List<BusTracking> getAllTracking(){

        return repository.findAll();

    }

}