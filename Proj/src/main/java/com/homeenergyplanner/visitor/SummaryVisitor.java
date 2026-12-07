package com.homeenergyplanner.visitor;

import com.homeenergyplanner.model.*;

import java.util.HashMap;
import java.util.Map;

public class SummaryVisitor implements HomeVisitor{
    private String scopeName;
    private double totalEquipmentBudget;
    private double totalAreaSqm;
    private double peakElectricalLoadWatts;
    private double estimatedMonthlyKwh;
    private int totalLumens;
    private int totalCoolingBtu;
    private int totalHeatingBtu;
    private final Map<String, Integer> deviceCountByType = new HashMap<>();
    private final Map<Sensor.Type, Integer> sensorCountByType = new HashMap<>();
    private int batterySensorsCount;
    private int wiredSensorsCount;

    @Override
    public void visit(Home home) {
        this.scopeName = home.getName();
    }

    @Override
    public void visit(Room room) {
        if(this.scopeName == null){
            this.scopeName = room.getName();
        }// home scope if not null

        this.totalAreaSqm += room.getAreaSqm();
    }

    @Override
    public void visit(Light light) {
        this.totalEquipmentBudget += light.getPrice();
        this.peakElectricalLoadWatts += light.getMaxWatts();
        this.totalLumens += light.getLumens();
        incrementDeviceCount("LIGHT");
    }

    @Override
    public void visit(ClimateUnit climateUnit) {
        this.totalEquipmentBudget += climateUnit.getPrice();
        this.peakElectricalLoadWatts += climateUnit.getMaxWatts();
        incrementDeviceCount("CLIMATE");

        ClimateUnit.Function function = climateUnit.getClimateFunction();

        int btu = climateUnit.getBtuCapacity();
        if(function == ClimateUnit.Function.COOLING || function == ClimateUnit.Function.BOTH){
            this.totalCoolingBtu += btu;
        }
        if(function == ClimateUnit.Function.HEATING || function == ClimateUnit.Function.BOTH){
            this.totalHeatingBtu += btu;
        }
    }

    @Override
    public void visit(Appliance appliance) {
        this.totalEquipmentBudget += appliance.getPrice();
        this.peakElectricalLoadWatts += appliance.getRatedWatts();
        this.estimatedMonthlyKwh += appliance.getAvgDailyKwh() * 30.0;
        incrementDeviceCount("APPLIANCE");
    }

    @Override
    public void visit(Sensor sensor) {
        this.totalEquipmentBudget += sensor.getPrice();
        incrementDeviceCount("SENSOR");

        if(sensor.getSensorType() != null){
            sensorCountByType.merge(sensor.getSensorType(), 1, Integer::sum);
        }

        if(sensor.getPowerSource() == Sensor.PowerSource.BATTERY){
            this.batterySensorsCount++;
        }else if(sensor.getPowerSource() == Sensor.PowerSource.WIRED){
            this.wiredSensorsCount++;
        }
    }

    public SummaryReport getReport(){
        double lightDensity = totalAreaSqm > 0 ? round2(totalLumens / totalAreaSqm) : 0.0;
        double coolingPerSqm = totalAreaSqm > 0 ? round2(totalCoolingBtu / totalAreaSqm) : 0.0;
        double heatingPerSqm = totalAreaSqm > 0 ? round2(totalHeatingBtu / totalAreaSqm) : 0.0;

        return new SummaryReport(
                scopeName,
                round2(totalEquipmentBudget),
                round2(totalAreaSqm),
                round2(peakElectricalLoadWatts),
                round2(estimatedMonthlyKwh),
                totalLumens,
                lightDensity,
                totalCoolingBtu,
                coolingPerSqm,
                totalHeatingBtu,
                heatingPerSqm,
                Map.copyOf(deviceCountByType),
                Map.copyOf(sensorCountByType),
                batterySensorsCount,
                wiredSensorsCount
        );
    }

    private void incrementDeviceCount(String type){
        deviceCountByType.merge(type, 1, Integer::sum);
    }

    private double round2(double v){
        return Math.round(v * 100.0) / 100.0;
    }
}
