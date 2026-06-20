package utility;

import enums.VehicleType;

public class generateAutoId {
    private static int personId=1;
    private static int driverId=1;
    private static int rideId=1;

    public static int generatePersonId(){
        return personId++;
    }

    public static int generateDriverId(){
        return driverId++;
    }

    public static int generateRideId(){
        return rideId++;
    }

    public static class VehicleTypeUtil {

        public static VehicleType getVehicleType(int choice){
                switch(choice){
                    case 1:
                        return VehicleType.CAR;
                    case 2:
                        return VehicleType.AUTO;
                    case 3:
                        return VehicleType.BIKE;
                    default:
                        return VehicleType.CAR;
                }
            }
    }
}
