package StrategyImplementations;

import Strategy.RideMatchingStrategy;
import entity.Driver;
import entity.Rider;

import java.util.List;

public class RideStrategy {
    private RideMatchingStrategy rideStrategy;

    public void setRideStrategy(RideMatchingStrategy rideStrategy) {
        this.rideStrategy = rideStrategy;
    }

    public Driver findDriverByStrategy(Rider rider, List<Driver> drivers){
        return rideStrategy.findDriver(rider,drivers);
    }

}
