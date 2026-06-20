package entity;

import enums.VehicleType;

import static utility.generateAutoId.generatePersonId;

public class Rider extends Person{
    private VehicleType requestedVehicleType;

    public Rider(String location, String name, VehicleType requestedVehicleType) {
        super(location, generatePersonId(), name);
        this.requestedVehicleType = requestedVehicleType;
    }

    public VehicleType getRequestedVehicleType() {
        return requestedVehicleType;
    }

    public void setRequestedVehicleType(VehicleType requestedVehicleType) {
        this.requestedVehicleType = requestedVehicleType;
    }
}
