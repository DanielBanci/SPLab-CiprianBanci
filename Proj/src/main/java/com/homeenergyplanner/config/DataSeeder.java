package com.homeenergyplanner.config;

import com.homeenergyplanner.model.*;
import com.homeenergyplanner.repository.CrudRepository;
import org.jspecify.annotations.NonNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataSeeder implements CommandLineRunner {

    private final CrudRepository<Home, Long> homeRepository;

    @Autowired
    public DataSeeder(CrudRepository<Home, Long> homeRepository) {
        this.homeRepository = homeRepository;
    }

    @Override
    public void run(String @NonNull ... args) {
        if (homeRepository.count() > 0) {
            return;
        }

        Home apartment = buildMainApartment();
        Home cabin = buildMountainCabin();

        homeRepository.save(apartment);
        homeRepository.save(cabin);
    }

    private Home buildMainApartment() {
        Home home = new Home();
        home.setName("Main Apartment");
        home.setAddress("Str. Republicii 12, Timisoara");

        // Room 1: Living Room (28 m2) — optimal lighting, cooling, and heating
        Room livingRoom = createRoom("Living Room", 1, 28.0);
        livingRoom.addDevice(createLight("Ceiling LED Chandelier", "Philips", 320.0, 48.0, 5600));
        livingRoom.addDevice(createClimate("Split AC 12000 BTU", "Daikin", 2800.0, 1100.0, 12000, ClimateUnit.Function.BOTH));
        livingRoom.addDevice(createAppliance("55-inch 4K OLED TV", "LG", 2400.0, 120.0, 0.5, Appliance.Category.ENTERTAINMENT));
        livingRoom.addDevice(createSensor("Ceiling Smoke Sensor", "Honeywell", 110.0, Sensor.Type.SMOKE, Sensor.PowerSource.BATTERY));

        // Room 2: Kitchen (14 m2) — high-load appliances, wired gas & battery flood sensors, no climate unit
        Room kitchen = createRoom("Kitchen", 1, 14.0);
        kitchen.addDevice(createLight("LED Ceiling Panel", "Osram", 140.0, 36.0, 4200));
        kitchen.addDevice(createAppliance("No-Frost Fridge", "Bosch", 3100.0, 150.0, 0.8, Appliance.Category.KITCHEN));
        kitchen.addDevice(createAppliance("Built-in Electric Oven", "Electrolux", 1900.0, 2500.0, 1.0, Appliance.Category.KITCHEN));
        kitchen.addDevice(createSensor("Natural Gas Sensor", "Orno", 160.0, Sensor.Type.GAS, Sensor.PowerSource.WIRED));
        kitchen.addDevice(createSensor("Under-Sink Flood Sensor", "Aqara", 95.0, Sensor.Type.FLOOD, Sensor.PowerSource.BATTERY));

        // Room 3: Bedroom (16 m2) — separate COOLING AC and HEATING convector in the same room
        Room bedroom = createRoom("Bedroom", 1, 16.0);
        bedroom.addDevice(createLight("Ceiling & Bedside LEDs", "IKEA", 210.0, 24.0, 2800));
        bedroom.addDevice(createClimate("Portable AC 9000 BTU", "Whirlpool", 1650.0, 950.0, 9000, ClimateUnit.Function.COOLING));
        bedroom.addDevice(createClimate("Electric Convector 1500W", "Tesy", 450.0, 1500.0, 5118, ClimateUnit.Function.HEATING));
        bedroom.addDevice(createSensor("Entry Motion Sensor", "Philips Hue", 180.0, Sensor.Type.MOTION, Sensor.PowerSource.BATTERY));

        home.addRoom(livingRoom);
        home.addRoom(kitchen);
        home.addRoom(bedroom);
        return home;
    }

    private Home buildMountainCabin() {
        Home home = new Home();
        home.setName("Mountain Cabin");
        home.setAddress("Str. Padurii 7, Valiug");

        // Main Hall (30 m2) — dim lighting and underpowered heating to showcase warning hints
        Room mainHall = createRoom("Main Hall", 0, 30.0);
        mainHall.addDevice(createLight("Rustic LED Pendant", "Eglo", 260.0, 30.0, 3300));
        mainHall.addDevice(createClimate("Oil Radiator 2000W", "DeLonghi", 520.0, 2000.0, 6824, ClimateUnit.Function.HEATING));
        mainHall.addDevice(createAppliance("Front-Load Washer", "Samsung", 2100.0, 2000.0, 0.7, Appliance.Category.LAUNDRY));
        mainHall.addDevice(createAppliance("Wi-Fi Router & UPS", "TP-Link", 380.0, 25.0, 0.3, Appliance.Category.OTHER));
        mainHall.addDevice(createSensor("Fireplace Smoke Sensor", "Honeywell", 110.0, Sensor.Type.SMOKE, Sensor.PowerSource.BATTERY));

        home.addRoom(mainHall);
        return home;
    }

    private Room createRoom(String name, int floor, double areaSqm) {
        Room room = new Room();
        room.setName(name);
        room.setFloor(floor);
        room.setAreaSqm(areaSqm);
        return room;
    }

    private Light createLight(String name, String brand, double price, double maxWatts, int lumens) {
        Light light = new Light();
        light.setName(name);
        light.setBrand(brand);
        light.setPrice(price);
        light.setMaxWatts(maxWatts);
        light.setLumens(lumens);
        return light;
    }

    private ClimateUnit createClimate(
            String name, String brand, double price, double maxWatts, int btuCapacity, ClimateUnit.Function function) {
        ClimateUnit unit = new ClimateUnit();
        unit.setName(name);
        unit.setBrand(brand);
        unit.setPrice(price);
        unit.setMaxWatts(maxWatts);
        unit.setBtuCapacity(btuCapacity);
        unit.setClimateFunction(function);
        return unit;
    }

    private Appliance createAppliance(
            String name, String brand, double price, double ratedWatts, double avgDailyKwh, Appliance.Category category) {
        Appliance appliance = new Appliance();
        appliance.setName(name);
        appliance.setBrand(brand);
        appliance.setPrice(price);
        appliance.setRatedWatts(ratedWatts);
        appliance.setAvgDailyKwh(avgDailyKwh);
        appliance.setCategory(category);
        return appliance;
    }

    private Sensor createSensor(
            String name, String brand, double price, Sensor.Type sensorType, Sensor.PowerSource powerSource) {
        Sensor sensor = new Sensor();
        sensor.setName(name);
        sensor.setBrand(brand);
        sensor.setPrice(price);
        sensor.setSensorType(sensorType);
        sensor.setPowerSource(powerSource);
        return sensor;
    }
}
