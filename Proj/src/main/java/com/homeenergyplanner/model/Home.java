package com.homeenergyplanner.model;

import com.homeenergyplanner.visitor.HomeVisitor;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
public class Home implements HomeElement{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Setter
    private String name;

    @Setter
    private String address;

    @Setter
    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Room> rooms;

    public Home(){
        this.rooms = new ArrayList<>();
    }

    public Home(Long id, String name, String address, List<Room> rooms) {
        this.id = id;
        this.name = name;
        this.address = address;
        this.rooms = rooms;
    }

    public void addRoom(Room room){
        rooms.add(room);
    }

    public void removeRoom(Room room){
        rooms.remove(room);
    }

    @Override
    public void accept(HomeVisitor visitor) {
        visitor.visit(this);
        for(Room r : rooms){
            r.accept(visitor);
        }
    }
}
