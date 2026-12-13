package com.smarttransport.model;

import jakarta.persistence.*;

@Entity
public class BusTracking {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    private String busNumber;


    private String currentLocation;


    private String status;


    private String driverName;



    public Long getId() {
        return id;
    }


    public void setId(Long id) {
        this.id = id;
    }


    public String getBusNumber() {
        return busNumber;
    }


    public void setBusNumber(String busNumber) {
        this.busNumber = busNumber;
    }


    public String getCurrentLocation() {
        return currentLocation;
    }


    public void setCurrentLocation(String currentLocation) {
        this.currentLocation = currentLocation;
    }


    public String getStatus() {
        return status;
    }


    public void setStatus(String status) {
        this.status = status;
    }


    public String getDriverName() {
        return driverName;
    }


    public void setDriverName(String driverName) {
        this.driverName = driverName;
    }

}