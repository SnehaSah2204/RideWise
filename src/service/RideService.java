package service;

import StrategyImplementations.DefaultFareStrategy;
import StrategyImplementations.FareStrategy;
import StrategyImplementations.PeakHourFareStrategy;
import StrategyImplementations.RideStrategy;
import entity.Driver;
import entity.Ride;
import entity.Rider;
import enums.RideStatus;
import exception.DriverNotFoundException;
import exception.RideNotFoundException;
import utility.InputUtil;
import java.time.LocalTime;

import java.util.List;
import java.util.Scanner;

public class RideService {
    private RideStrategy driverStrategy;
    private FareStrategy fareStrategy;

    public RideService(
            RideStrategy driverStrategy,
            FareStrategy fareStrategy) {

        this.driverStrategy = driverStrategy;
        this.fareStrategy = fareStrategy;
    }

    private boolean isPeakHour() {
        LocalTime currentTime = LocalTime.now();
        return (currentTime.isAfter(LocalTime.of(9, 0)) && currentTime.isBefore(LocalTime.of(11, 0))) || (currentTime.isAfter(LocalTime.of(18, 0)) && currentTime.isBefore(LocalTime.of(21, 0)));
    }

    public Ride requestRide(Rider rider, List<Driver> drivers,double distance,Scanner sc,List<Ride> rides){
        Driver rideDriver = driverStrategy.findDriverByStrategy(rider,drivers);
        if(rideDriver == null){
            throw new DriverNotFoundException("No suitable driver available");
        }
        Ride ride = new Ride(rider,rideDriver,distance, RideStatus.REQUESTED,0.0);
        if(isPeakHour()){
            fareStrategy.setFareStrategy(new PeakHourFareStrategy());
            System.out.println("Peak hour pricing applied.");
        }
        else{
            fareStrategy.setFareStrategy(new DefaultFareStrategy());
        }
        double rideFare = fareStrategy.calculateFareWithStrategy(ride);
        ride.setFare(rideFare);
        System.out.println("Ride fare for distance "+ distance+ " is Rs. "+ rideFare);
        System.out.println("Press 1 to confirm, 2 to decline");
        int choice = InputUtil.readInt(sc);
        sc.nextLine();
        if(choice==1){
            rideDriver.setAvailableStatus(false);
            ride.setRideStatus(RideStatus.ASSIGNED);
            rides.add(ride);
            return ride;
        }
        else {
            ride.setRideStatus(RideStatus.CANCELLED);
            return null;
        }
    }

    public Ride getRideById(int rideId, List<Ride> allRides){
        return allRides.stream().filter(ride -> ride.getRideId()==rideId).findFirst().orElseThrow(() ->
                new RideNotFoundException("Ride with id " + rideId + " not found"));
    }
}
