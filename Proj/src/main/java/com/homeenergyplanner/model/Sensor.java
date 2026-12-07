package com.homeenergyplanner.model;

import com.homeenergyplanner.visitor.HomeVisitor;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@NoArgsConstructor(force = true)
@Setter
@Getter
public class Sensor extends Device{
    public enum Type{
        SMOKE,
        GAS,
        MOTION,
        FLOOD
    }

    public enum PowerSource{
        BATTERY,
        WIRED
    }

    @Enumerated(EnumType.STRING)
    private Type sensorType;

    @Enumerated(EnumType.STRING)
    private PowerSource powerSource;

    public Sensor(String name, String brand, double price, Type sensorType, PowerSource powerSource) {
        super(name, brand, price);
        this.sensorType = sensorType;
        this.powerSource = powerSource;
    }

    @Override
    public void accept(HomeVisitor visitor) {
        visitor.visit(this);
    }
}
