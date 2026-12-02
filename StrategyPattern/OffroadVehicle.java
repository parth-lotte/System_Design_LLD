package StrategyPattern;

import StrategyPattern.Strategy.SportyDrive;

public class OffroadVehicle extends Vehicle {

    OffroadVehicle() {
        super(new SportyDrive());
    }
}