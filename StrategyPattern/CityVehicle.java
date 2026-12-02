package StrategyPattern;

import StrategyPattern.Strategy.NormalDrive;

public class CityVehicle extends Vehicle {

    CityVehicle() {
        super(new NormalDrive());
    }
}
