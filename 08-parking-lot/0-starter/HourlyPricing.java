import java.time.Instant;
import java.util.Map;

class HourlyPricing implements PricingStrategy {
    private final Map<VehicleType, Long> ratePerHour;

    HourlyPricing(Map<VehicleType, Long> ratePerHour) { this.ratePerHour = ratePerHour; }

    // TODO: round the stay up to full hours (minimum 1) and multiply by the rate
    public long fee(Ticket ticket, Instant exitTime) { throw new UnsupportedOperationException("TODO"); }
}
