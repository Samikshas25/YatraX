package com.smarttransport.repository;


import com.smarttransport.model.BusTracking;
import org.springframework.data.jpa.repository.JpaRepository;


public interface BusTrackingRepository
        extends JpaRepository<BusTracking,Long> {


}