import java.time.Instant;

class FlatPricing implements PricingStrategy {
    private final long amount;

    FlatPricing(long amount) { this.amount = amount; }

    public long fee(Ticket ticket, Instant exitTime) { return amount; }
}
