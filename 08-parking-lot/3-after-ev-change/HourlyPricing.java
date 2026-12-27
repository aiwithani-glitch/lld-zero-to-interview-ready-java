import java.time.Duration;
import java.time.Instant;
import java.util.Map;

class HourlyPricing implements PricingStrategy {
    private final Map<VehicleType, Long> ratePerHour;

    HourlyPricing(Map<VehicleType, Long> ratePerHour) {
        this.ratePerHour = ratePerHour;
    }

    public long fee(Ticket ticket, Instant exitTime) {
        long minutes = Duration
            .between(ticket.entryTime(), exitTime).toMinutes();
        long hours = Math.max(1, (minutes + 59) / 60);   // round up
        return hours * ratePerHour.get(ticket.vehicle().type());
    }
}
