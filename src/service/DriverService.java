package service;

import entity.Driver;
import entity.FareReceipt;
import entity.Ride;
import enums.RideStatus;
import enums.VehicleType;
import exception.RideNotFoundException;
import utility.VehicleTypeUtil;

import java.util.Date;
import java.util.List;


public class DriverService {
    RideService rideService;

    public DriverService(RideService rideService){
        this.rideService = rideService;
    }

    public Driver registerDriver(String location,String name,VehicleType vehicleType){
        return new Driver(location,name,true,vehicleType);
    }

    public void listAvailableDrivers(List<Driver> drivers){
        drivers.stream().filter(Driver::getAvailableStatus).forEach(driver -> System.out.println(
                                "Id: " + driver.getId() + ", Name: " + driver.getName()+
                        " Location: " + driver.getLocation() + ", Vehicle Type : " + driver.getVehicleType()+
                        " Available Status: " + driver.getAvailableStatus()
                        )
                );

    }

    public Driver updateDriverAvailability(Driver driver,boolean status){
        driver.setAvailableStatus(status);
        return  driver;
    }

    public void completeRide(int rideId, List<Ride> rides) {
        try {Ride ride = rideService.getRideById(rideId, rides);
            ride.setRideStatus(RideStatus.COMPLETED);
            FareReceipt receipt = new FareReceipt(ride.getRideId(), ride.getFare(), new Date());
            ride.getDriver().setNoOfRides(ride.getDriver().getNoOfRides() + 1);
            updateDriverAvailability(ride.getDriver(), true);
            System.out.println("destination reached");
            System.out.println("total fare is: " + ride.getFare());
            System.out.println("Receipt Generated");
            System.out.println("Ride Id : " + receipt.getRideId());
            System.out.println("Amount : " + receipt.getAmount());
            System.out.println("Generated At : " + receipt.getGeneratedAt());
            System.out.println("Thank you for travelling with us");
        } catch (RideNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }
}


