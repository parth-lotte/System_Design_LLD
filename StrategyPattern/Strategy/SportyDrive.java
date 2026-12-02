package StrategyPattern.Strategy;

public class SportyDrive implements DriveStrategy {
    @Override
    public void drive() {
        System.out.println("Sporty Drive");
    }
}
