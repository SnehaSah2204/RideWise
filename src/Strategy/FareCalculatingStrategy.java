package Strategy;

import entity.Ride;

public interface FareCalculatingStrategy {
        double calculateFare(Ride ride);
}
