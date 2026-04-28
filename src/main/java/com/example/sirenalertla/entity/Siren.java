package com.example.sirenalertla.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Siren {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String location;
    private String status;
    private double latitude;
    private double longitude;


    @ManyToMany
    @JoinTable(
            name = "siren_fire",
            joinColumns = @JoinColumn(name = "siren_id"),
            inverseJoinColumns = @JoinColumn(name = "fire_id")
    )
    private List<Fire> fires;

    public Siren(Long id, String location, String status,  double latitude, double longitude) {
        this.id = id;
        this.location = location;
        this.status = status;
        this.latitude = latitude;
        this.longitude = longitude;
}

    public Siren() {}

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public double getLatitude() {
        return latitude;
    }

    public void setLatitude(double length) {
        this.latitude = length;
    }

    public double getLongitude() {
        return longitude;
    }

    public void setLongitude(double longitude) {
        this.longitude = longitude;
    }
}


