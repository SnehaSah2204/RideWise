package StrategyImplementations;

import Strategy.RideMatchingStrategy;
import entity.Driver;
import entity.Rider;

import java.util.List;

public class NearestDriverStrategy implements RideMatchingStrategy {
    @Override
    public Driver findDriver(Rider rider, List<Driver> drivers) {
        return drivers.stream().filter(driver -> driver.getAvailableStatus()==true)
                .filter(driver -> driver.getVehicleType()==rider.getRequestedVehicleType())
                .filter(driver -> driver.getLocation().equals(rider.getLocation()))
                        .findFirst().orElse(null);
    }
}
