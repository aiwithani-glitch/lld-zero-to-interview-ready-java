import java.time.Instant;

interface PricingStrategy {
    long fee(Ticket ticket, Instant exitTime);
}
