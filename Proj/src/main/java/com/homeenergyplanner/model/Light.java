package com.homeenergyplanner.model;

import com.homeenergyplanner.visitor.HomeVisitor;
import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@NoArgsConstructor(force = true)
@Setter
@Getter
public class Light extends Device {
    private double maxWatts;
    private int lumens;

    public Light(String name, String brand, double price, double maxWatts, int lumens) {
        super(name, brand, price);
        this.maxWatts = maxWatts;
        this.lumens = lumens;
    }

    @Override
    public void accept(HomeVisitor visitor) {
        visitor.visit(this);
    }
}
