package entity;

import enums.VehicleType;

import static utility.generateAutoId.generateDriverId;

public class Driver extends Person{
    private boolean availableStatus;
    private VehicleType vehicleType;
    private int noOfRides;

    public Driver(String location, String name, boolean availableStatus, VehicleType vehicleType) {
        super(location, generateDriverId(), name);
        this.availableStatus = availableStatus;
        this.vehicleType = vehicleType;
        this.noOfRides=0;
    }

    public VehicleType getVehicleType() {
        return vehicleType;
    }

    public void setVehicleType(VehicleType vehicleType) {
        this.vehicleType = vehicleType;
    }

    public boolean getAvailableStatus() {
        return availableStatus;
    }

    public void setAvailableStatus(boolean availableStatus) {
        this.availableStatus = availableStatus;
    }

    public int getNoOfRides() {
        return noOfRides;
    }

    public void setNoOfRides(int noOfRides) {
        this.noOfRides = noOfRides;
    }
}
