import java.util.List;
import java.util.Optional;

class NearestSpotFinder implements SpotFinder {
    public Optional<Spot> find(List<Floor> floors, VehicleType type) {
        for (SpotType wanted : type.allowedSpots())
            for (Floor floor : floors)
                for (Spot spot : floor.spots())
                    if (spot.type() == wanted && spot.isFree())
                        return Optional.of(spot);
        return Optional.empty();
    }
}
