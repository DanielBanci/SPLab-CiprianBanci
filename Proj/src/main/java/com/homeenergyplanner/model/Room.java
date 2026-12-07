package com.homeenergyplanner.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
public class Room{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Setter
    private String name;

    @Setter
    private int floor;

    @Setter
    private double areaSqm;

    @Setter
    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Device> devices;

    public Room(){
        devices = new ArrayList<>();
    }

    public Room(Long id, String name, int floor, double areaSqm, List<Device> devices) {
        this.id = id;
        this.name = name;
        this.floor = floor;
        this.areaSqm = areaSqm;
        this.devices = devices;
    }

    public void addDevice(Device device){
        devices.add(device);
    }

    public void removeDevice(Device device){
        devices.remove(device);
    }
}
