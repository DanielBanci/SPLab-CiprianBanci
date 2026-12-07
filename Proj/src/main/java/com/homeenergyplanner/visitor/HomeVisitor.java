package com.homeenergyplanner.visitor;

import com.homeenergyplanner.model.*;

public interface HomeVisitor {
    void visit(Home home);
    void visit(Room room);
    void visit(Light light);
    void visit(ClimateUnit climateUnit);
    void visit(Appliance appliance);
    void visit(Sensor sensor);
}
