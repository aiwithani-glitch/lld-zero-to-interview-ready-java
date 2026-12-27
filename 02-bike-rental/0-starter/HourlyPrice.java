import java.time.LocalDateTime;

class HourlyPrice implements PricePolicy {
    // TODO: hours x the model's hourly rate. Part of an hour counts as a full hour.
    public long price(Rental rental, LocalDateTime returnedAt) { throw new UnsupportedOperationException("TODO"); }
}
