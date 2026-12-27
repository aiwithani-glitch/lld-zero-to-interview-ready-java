import java.time.Clock;
import java.util.List;

class ParkingLot {
    // TODO: fields. Which class keeps the active tickets?

    ParkingLot(List<Floor> floors, SpotFinder finder,
               PricingStrategy pricing, Clock clock) {
        // TODO
    }

    // TODO: find a spot, try to take it, retry if another gate was faster, return a ticket.
    //       Throw IllegalStateException when the lot is full.
    Ticket park(Vehicle v) { throw new UnsupportedOperationException("TODO"); }

    // TODO: return the fee and free the spot.
    //       Throw IllegalArgumentException for an unknown or already used ticket.
    long exit(String ticketId) { throw new UnsupportedOperationException("TODO"); }
}
