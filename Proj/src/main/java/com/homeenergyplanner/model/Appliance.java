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
public class Appliance extends Device{

    public enum Category{
        KITCHEN,
        LAUNDRY,
        ENTERTAINMENT,
        OTHER
    }

    private double ratedWatts;
    private double avgDailyKwh;

    @Enumerated(EnumType.STRING)
    private Category category;

    public Appliance(String name, String brand, double price, double ratedWatts, double avgDailyKwh, Category category) {
        super(name, brand, price);
        this.ratedWatts = ratedWatts;
        this.avgDailyKwh = avgDailyKwh;
        this.category = category;
    }

    @Override
    public void accept(HomeVisitor visitor) {
        visitor.visit(this);
    }
}
