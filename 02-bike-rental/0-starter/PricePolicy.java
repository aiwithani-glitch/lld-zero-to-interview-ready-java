import java.time.LocalDateTime;

interface PricePolicy {
    long price(Rental rental, LocalDateTime returnedAt);
}
