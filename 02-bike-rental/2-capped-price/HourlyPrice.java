import java.time.Duration;
import java.time.LocalDateTime;

class HourlyPrice implements PricePolicy {

    public long price(Rental rental, LocalDateTime returnedAt) {
        long minutes = Duration
            .between(rental.start(), returnedAt).toMinutes();
        long hours = (minutes + 59) / 60;
        return hours * rental.bike().model().hourlyRate();
    }
}
