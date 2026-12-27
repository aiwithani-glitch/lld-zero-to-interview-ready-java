import java.time.Clock;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

class ParkingLot {
    private final List<Floor> floors;
    private final SpotFinder finder;
    private final PricingStrategy pricing;
    private final Clock clock;
    private final Map<String, Ticket> active = new ConcurrentHashMap<>();

    ParkingLot(List<Floor> floors, SpotFinder finder,
               PricingStrategy pricing, Clock clock) {
        this.floors = floors;
        this.finder = finder;
        this.pricing = pricing;
        this.clock = clock;
    }

    Ticket park(Vehicle v) {
        while (true) {
            Spot spot = finder.find(floors, v.type())
                .orElseThrow(() -> new IllegalStateException(
                    "Lot full for " + v.type()));
            if (spot.tryPark(v)) {
                Ticket t = new Ticket(
                    newId(), v, spot, clock.instant());
                active.put(t.id(), t);
                return t;
            }
            // another gate took this spot first: look again
        }
    }

    long exit(String ticketId) {
        Ticket t = active.remove(ticketId);
        if (t == null)
            throw new IllegalArgumentException("Invalid ticket");
        long fee = pricing.fee(t, clock.instant());
        t.spot().release();
        return fee;
    }

    private String newId() { return UUID.randomUUID().toString().substring(0, 8); }
}
