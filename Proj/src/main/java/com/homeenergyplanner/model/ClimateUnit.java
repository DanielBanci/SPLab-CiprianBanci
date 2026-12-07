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
public class ClimateUnit extends Device {

    public enum Function{
        COOLING,
        HEATING,
        BOTH
    }

    private double maxWatts;
    private int btuCapacity;

    @Enumerated(EnumType.STRING)
    private Function climateFunction = Function.BOTH;

    public ClimateUnit(String name, String brand, double price, double maxWatts, int btuCapacity,
                       Function climateFunction) {
        super(name, brand, price);
        this.maxWatts = maxWatts;
        this.btuCapacity = btuCapacity;
        this.climateFunction = climateFunction;
    }

    @Override
    public void accept(HomeVisitor visitor) {
        visitor.visit(this);
    }
}
