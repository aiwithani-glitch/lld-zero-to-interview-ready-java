import java.util.List;

enum VehicleType {
    BIKE, CAR, TRUCK;

    // TODO: let each vehicle type carry the spots it can use, best fit first
    List<SpotType> allowedSpots() { throw new UnsupportedOperationException("TODO"); }
}
