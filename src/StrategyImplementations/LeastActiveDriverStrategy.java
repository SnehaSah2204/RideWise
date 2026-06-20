package StrategyImplementations;

import Strategy.RideMatchingStrategy;
import entity.Driver;
import entity.Rider;

import java.util.Comparator;
import java.util.List;

public class LeastActiveDriverStrategy implements RideMatchingStrategy {
    @Override
    public Driver findDriver(Rider rider, List<Driver> drivers) {
        return drivers.stream()
                .filter(driver -> driver.getVehicleType() == rider.getRequestedVehicleType())
                .filter(Driver::getAvailableStatus)
                .filter(driver -> driver.getLocation().equals(rider.getLocation()))
                .min(Comparator.comparingInt(Driver::getNoOfRides))
                .orElse(null);
    }
}
