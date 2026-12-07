package com.homeenergyplanner.model;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Inheritance(strategy = InheritanceType.JOINED)
@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, include = JsonTypeInfo.As.PROPERTY, property = "type")
@JsonSubTypes({
        @JsonSubTypes.Type(value = Light.class, name = "LIGHT"),
        @JsonSubTypes.Type(value = ClimateUnit.class, name = "CLIMATE"),
        @JsonSubTypes.Type(value = Appliance.class, name = "APPLIANCE"),
        @JsonSubTypes.Type(value = Sensor.class, name = "SENSOR"),
})
@NoArgsConstructor(force = true)
@Getter
public abstract class Device implements HomeElement{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Setter
    private String name;

    @Setter
    private String brand;

    @Setter
    private double price;

    public Device(String name, String brand, double price) {
        this.name = name;
        this.brand = brand;
        this.price = price;
    }
}
