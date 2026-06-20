package service;

import entity.Rider;
import enums.VehicleType;
import exception.RiderNotFoundException;

import java.util.List;

public class RiderService {

    public Rider registerRider(String name, String location, VehicleType vehicleType){
        return new Rider(location,name,vehicleType);
    }

    public Rider getRiderById(int riderId, List<Rider> riders){
        return riders.stream().filter(rider -> rider.getId()==riderId).findFirst().orElseThrow(() ->
                new RiderNotFoundException("Rider with id " + riderId + " not found"
                ));}
}
