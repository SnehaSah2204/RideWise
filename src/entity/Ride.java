package entity;

import enums.RideStatus;

import static utility.generateAutoId.generateRideId;

public class Ride {
    private int rideId;
    private Rider rider;
    private Driver driver;
    private double distance;
    private RideStatus rideStatus;
    private double fare;

    public Ride( Rider rider, Driver driver, double distance, RideStatus rideStatus,Double fare) {
        this.rideId = generateRideId();
        this.rider = rider;
        this.driver = driver;
        this.distance = distance;
        this.rideStatus = rideStatus;
        this.fare=fare;
    }

    public int getRideId() {
        return rideId;
    }

    public Rider getRider() {
        return rider;
    }

    public void setRider(Rider rider) {
        this.rider = rider;
    }

    public Driver getDriver() {
        return driver;
    }

    public void setDriver(Driver driver) {
        this.driver = driver;
    }

    public double getDistance() {
        return distance;
    }

    public void setDistance(double distance) {
        this.distance = distance;
    }

    public RideStatus getRideStatus() {
        return rideStatus;
    }

    public void setRideStatus(RideStatus rideStatus) {
        this.rideStatus = rideStatus;
    }

    public double getFare() {
        return fare;
    }

    public void setFare(double fare) {
        this.fare = fare;
    }
}
