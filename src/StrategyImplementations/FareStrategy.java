package StrategyImplementations;

import Strategy.FareCalculatingStrategy;
import entity.Ride;

public class FareStrategy {
    private FareCalculatingStrategy fareStrategy;

    public void setFareStrategy(FareCalculatingStrategy fareStrategy) {
        this.fareStrategy = fareStrategy;
    }

    public double calculateFareWithStrategy(Ride ride){
        return fareStrategy.calculateFare(ride);
    }
}
