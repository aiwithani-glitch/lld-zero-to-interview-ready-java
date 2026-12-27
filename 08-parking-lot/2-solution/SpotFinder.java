import java.util.List;
import java.util.Optional;

interface SpotFinder {
    Optional<Spot> find(List<Floor> floors, VehicleType type);
}
