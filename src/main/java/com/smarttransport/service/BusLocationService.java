package com.smarttransport.service;

import com.smarttransport.model.BusLocation;
import com.smarttransport.repository.BusLocationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class BusLocationService {

    @Autowired
    private BusLocationRepository repository;

    public BusLocation saveLocation(BusLocation location) {

        location.setUpdatedAt(LocalDateTime.now());

        return repository.save(location);
    }

    public List<BusLocation> getAllLocations() {

        return repository.findAll();
    }

    public BusLocation getLocation(Long id) {

        return repository.findById(id).orElse(null);
    }
}