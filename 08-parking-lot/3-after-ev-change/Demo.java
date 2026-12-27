import java.time.*;
import java.util.*;

public class Demo {
    /** A clock we can move forward, so a 3-hour stay takes no time to test. */
    static class TestClock extends Clock {
        private Instant now = Instant.parse("2026-12-24T09:00:00Z");
        void forward(Duration d) { now = now.plus(d); }
        public Instant instant() { return now; }
        public ZoneId getZone() { return ZoneOffset.UTC; }
        public Clock withZone(ZoneId z) { return this; }
    }

    static List<Floor> floors() {
        return List.of(
            new Floor(1, List.of(new Spot("F1-S1", SpotType.SMALL), new Spot("F1-M1", SpotType.MEDIUM),
                new Spot("F1-C1", SpotType.CHARGING))),
            new Floor(2, List.of(new Spot("F2-M1", SpotType.MEDIUM), new Spot("F2-L1", SpotType.LARGE))));
    }

    public static void main(String[] args) {
        TestClock clock = new TestClock();
        PricingStrategy hourly = new HourlyPricing(Map.of(
            VehicleType.BIKE, 10L, VehicleType.CAR, 20L, VehicleType.TRUCK, 50L,
            VehicleType.ELECTRIC_CAR, 25L));
        ParkingLot lot = new ParkingLot(floors(), new NearestSpotFinder(), hourly, clock);

        Ticket bike  = park(lot, "MH12AB1234", VehicleType.BIKE);
        Ticket car   = park(lot, "MH14CD5678", VehicleType.CAR);
        Ticket truck = park(lot, "KA01EF9012", VehicleType.TRUCK);

        Ticket ev    = park(lot, "MH12EV0001", VehicleType.ELECTRIC_CAR);

        try { park(lot, "MH09GH3456", VehicleType.TRUCK); }
        catch (IllegalStateException e) { System.out.println("TRUCK MH09GH3456 -> " + e.getMessage()); }

        clock.forward(Duration.ofMinutes(130));
        System.out.println("-- 2h 10m later --");
        System.out.println("CAR   exit, fee Rs " + lot.exit(car.id()));
        System.out.println("EV    exit, fee Rs " + lot.exit(ev.id()));
        try { lot.exit(car.id()); }
        catch (IllegalArgumentException e) { System.out.println("CAR   exit again -> " + e.getMessage()); }
    }

    static Ticket park(ParkingLot lot, String plate, VehicleType type) {
        Ticket t = lot.park(new Vehicle(plate, type));
        System.out.printf("%-12s %s -> %s%n", type, plate, t.spot().id());
        return t;
    }
}
