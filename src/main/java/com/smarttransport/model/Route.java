package com.smarttransport.model;


import jakarta.persistence.*;


@Entity
@Table(name = "routes")
public class Route {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    private String routeName;


    private String source;


    private String destination;


    private Double distance;


    private String duration;


    private Double fare;


    private String status;



    // Default Constructor

    public Route() {

    }



    // Getters and Setters


    public Long getId() {
        return id;
    }


    public void setId(Long id) {
        this.id = id;
    }



    public String getRouteName() {
        return routeName;
    }


    public void setRouteName(String routeName) {
        this.routeName = routeName;
    }



    public String getSource() {
        return source;
    }


    public void setSource(String source) {
        this.source = source;
    }



    public String getDestination() {
        return destination;
    }


    public void setDestination(String destination) {
        this.destination = destination;
    }



    public Double getDistance() {
        return distance;
    }


    public void setDistance(Double distance) {
        this.distance = distance;
    }



    public String getDuration() {
        return duration;
    }


    public void setDuration(String duration) {
        this.duration = duration;
    }



    public Double getFare() {
        return fare;
    }


    public void setFare(Double fare) {
        this.fare = fare;
    }



    public String getStatus() {
        return status;
    }


    public void setStatus(String status) {
        this.status = status;
    }

}