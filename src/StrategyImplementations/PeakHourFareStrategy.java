package StrategyImplementations;

import Strategy.FareCalculatingStrategy;
import entity.Ride;
import enums.VehicleType;

public class PeakHourFareStrategy implements FareCalculatingStrategy {
    @Override
    public double calculateFare(Ride ride) {
        if (ride.getDriver().getVehicleType().equals(VehicleType.CAR)){
            return ride.getDistance()*20;
        }
        if (ride.getDriver().getVehicleType().equals(VehicleType.AUTO)){
            return ride.getDistance()*15;
        }
        if (ride.getDriver().getVehicleType().equals(VehicleType.BIKE)){
            return ride.getDistance()*10;
        }
        return 0.00;
    }
}
