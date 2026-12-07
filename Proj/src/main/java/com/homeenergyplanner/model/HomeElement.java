package com.homeenergyplanner.model;

import com.homeenergyplanner.visitor.HomeVisitor;

public interface HomeElement {
    void accept(HomeVisitor visitor);
}
