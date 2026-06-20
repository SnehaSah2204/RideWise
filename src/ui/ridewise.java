package ui;

import StrategyImplementations.*;
import entity.Driver;
import entity.Ride;
import entity.Rider;
import enums.VehicleType;
import exception.DriverNotFoundException;
import exception.RiderNotFoundException;
import service.DriverService;
import service.RideService;
import service.RiderService;
import utility.InputUtil;
import utility.VehicleTypeUtil;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ridewise {
    public static void main (String args[]){
        Scanner sc = new Scanner(System.in);
        List<Driver> allDrivers = new ArrayList<>();
        List<Rider> allRiders = new ArrayList<>();
        List<Ride> allRides = new ArrayList<>();
        RideStrategy rideStrategy = new RideStrategy();
        rideStrategy.setRideStrategy(new NearestDriverStrategy());
        FareStrategy fareStrategy = new FareStrategy();
        fareStrategy.setFareStrategy(new DefaultFareStrategy());
        RideService rideService = new RideService(rideStrategy, fareStrategy);
        RiderService riderService = new RiderService();
        DriverService driverService = new DriverService(rideService);
        boolean running = true;
        while (running) {
            System.out.println("Press 1 to Add Rider");
            System.out.println("Press 2 to Add Driver");
            System.out.println("Press 3 to View Available Drivers");
            System.out.println("Press 4 to Request Ride");
            System.out.println("Press 5 to Complete Ride");
            System.out.println("Press 6 to View Rides");
            System.out.println("Press 7 to Exit");
            int choice = InputUtil.readInt(sc);
            switch (choice) {
                case 1:
                    System.out.println("Enter Rider Name:");
                    String riderName = sc.nextLine();
                    System.out.println("Enter Rider Location:");
                    String riderLocation = sc.nextLine();
                    System.out.println("Select Vehicle Type:");
                    System.out.println("1. CAR");
                    System.out.println("2. AUTO");
                    System.out.println("3. BIKE");
                    int riderVehicleChoice = InputUtil.readInt(sc);
                    VehicleType riderVehicle;
                    if (riderVehicleChoice == 1)
                        riderVehicle = VehicleType.CAR;
                    else if (riderVehicleChoice == 2)
                        riderVehicle = VehicleType.AUTO;
                    else
                        riderVehicle = VehicleType.BIKE;
                    Rider rider = riderService.registerRider(riderName, riderLocation, riderVehicle);
                    allRiders.add(rider);
                    System.out.println("Rider Registered Successfully");
                    System.out.println("Rider Id: " + rider.getId());
                    break;
                case 2:
                    System.out.println("Enter Driver Name:");
                    String driverName = sc.nextLine();
                    System.out.println("Enter Driver Location:");
                    String driverLocation = sc.nextLine();
                    System.out.println("Select Vehicle Type:");
                    System.out.println("Enter 1 for CAR");
                    System.out.println("Enter 2 for AUTO");
                    System.out.println("Enter 3 for BIKE");
                    int driverVehicleChoice = InputUtil.readInt(sc);
                    VehicleType driverVehicle;
                    if (driverVehicleChoice == 1)
                        driverVehicle = VehicleType.CAR;
                    else if (driverVehicleChoice == 2)
                        driverVehicle = VehicleType.AUTO;
                    else
                        driverVehicle = VehicleType.BIKE;
                    Driver driver = driverService.registerDriver(driverLocation, driverName, driverVehicle);
                    allDrivers.add(driver);
                    System.out.println("Driver Registered Successfully");
                    System.out.println("Driver Id: " + driver.getId());
                    break;
                case 3:
                    driverService.listAvailableDrivers(allDrivers);
                    break;
                case 4:
                    System.out.println("Enter Rider Id:");
                    int riderId = InputUtil.readInt(sc);
                    Rider rideRider;
                    try {
                        rideRider = riderService.getRiderById(riderId, allRiders);
                    } catch (RiderNotFoundException e) {
                        System.out.println(e.getMessage());
                        break;
                    }
                    System.out.println("Enter Distance:");
                    double distance = sc.nextDouble();
                    sc.nextLine();
                    System.out.println("Select Request Type");
                    System.out.println("1. Priority Ride");
                    System.out.println("2. Normal Ride");
                    int requestType = InputUtil.readInt(sc);
                    if (requestType == 1) {
                        rideStrategy.setRideStrategy(new NearestDriverStrategy());
                    } else {
                        rideStrategy.setRideStrategy(new LeastActiveDriverStrategy());
                    }
                    try {
                        Ride ride = rideService.requestRide(rideRider, allDrivers, distance, sc, allRides);
                        if (ride != null) {
                            System.out.println("Ride Created Successfully");
                            System.out.println("Ride Id : " + ride.getRideId());
                        }
                    } catch (DriverNotFoundException e) {
                        System.out.println(e.getMessage());
                    }
                    break;
                case 5:
                    System.out.println("Enter Ride Id:");
                    int rideId = InputUtil.readInt(sc);
                    driverService.completeRide(rideId, allRides);
                    break;
                case 6:
                    if (allRides.isEmpty()) {
                        System.out.println("No rides available");
                    } else {
                        allRides.forEach(rideObj ->
                                System.out.println("Ride Id: " + rideObj.getRideId() + ", Rider: " + rideObj.getRider().getName() + ", Driver: " + rideObj.getDriver().getName() + ", Status: " + rideObj.getRideStatus() + ", Fare: " + rideObj.getFare()));
                    }
                    break;
                case 7:
                    running = false;
                    System.out.println("Thank you for using RideWise");
                    break;
                default:
                    System.out.println("Invalid Choice");
            }
        }
        sc.close();
    }
}