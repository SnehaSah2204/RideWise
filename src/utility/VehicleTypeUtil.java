package utility;

import enums.VehicleType;

public class VehicleTypeUtil {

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