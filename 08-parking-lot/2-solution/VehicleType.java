import java.util.List;

enum VehicleType {
    BIKE(SpotType.SMALL, SpotType.MEDIUM),
    CAR(SpotType.MEDIUM, SpotType.LARGE),
    TRUCK(SpotType.LARGE);

    private final List<SpotType> allowedSpots;   // best fit first

    VehicleType(SpotType... spots) {
        this.allowedSpots = List.of(spots);
    }

    List<SpotType> allowedSpots() { return allowedSpots; }
}
