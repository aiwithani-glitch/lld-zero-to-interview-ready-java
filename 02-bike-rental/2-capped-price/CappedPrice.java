import java.time.LocalDateTime;

class CappedPrice implements PricePolicy {
    private final PricePolicy rule;
    private final long limit;

    CappedPrice(PricePolicy rule, long limit) {
        this.rule = rule;
        this.limit = limit;
    }

    public long price(Rental rental, LocalDateTime returnedAt) {
        return Math.min(limit, rule.price(rental, returnedAt));
    }
}
