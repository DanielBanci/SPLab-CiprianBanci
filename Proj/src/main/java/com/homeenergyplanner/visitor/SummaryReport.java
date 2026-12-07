package com.homeenergyplanner.visitor;

import com.homeenergyplanner.model.Sensor;
import lombok.Getter;

import java.util.Map;

@Getter
public class SummaryReport {
    private final String scopeName;
    private final double totalEquipmentBudget;
    private final double totalAreaSqm;
    private final double peakElectricalLoadWatts;
    private final double estimatedMonthlyKwh;
    private final int totalLumens;
    private final double lightDensityLumensPerSqm;
    private final int totalCoolingBtu;
    private final double coolingBtuPerSqm;
    private final int totalHeatingBtu;
    private final double heatingBtuPerSqm;
    private final Map<String, Integer> deviceCountByType;
    private final Map<Sensor.Type, Integer> sensorCountByType;
    private final int batterySensorsCount;
    private final int wiredSensorsCount;

    public SummaryReport(
            String scopeName,
            double totalEquipmentBudget,
            double totalAreaSqm,
            double peakElectricalLoadWatts,
            double estimatedMonthlyKwh,
            int totalLumens,
            double lightDensityLumensPerSqm,
            int totalCoolingBtu,
            double coolingBtuPerSqm,
            int totalHeatingBtu,
            double heatingBtuPerSqm,
            Map<String, Integer> deviceCountByType,
            Map<Sensor.Type, Integer> sensorCountByType,
            int batterySensorsCount,
            int wiredSensorsCount) {
        this.scopeName = scopeName;
        this.totalEquipmentBudget = totalEquipmentBudget;
        this.totalAreaSqm = totalAreaSqm;
        this.peakElectricalLoadWatts = peakElectricalLoadWatts;
        this.estimatedMonthlyKwh = estimatedMonthlyKwh;
        this.totalLumens = totalLumens;
        this.lightDensityLumensPerSqm = lightDensityLumensPerSqm;
        this.totalCoolingBtu = totalCoolingBtu;
        this.coolingBtuPerSqm = coolingBtuPerSqm;
        this.totalHeatingBtu = totalHeatingBtu;
        this.heatingBtuPerSqm = heatingBtuPerSqm;
        this.deviceCountByType = deviceCountByType;
        this.sensorCountByType = sensorCountByType;
        this.batterySensorsCount = batterySensorsCount;
        this.wiredSensorsCount = wiredSensorsCount;
    }
}
