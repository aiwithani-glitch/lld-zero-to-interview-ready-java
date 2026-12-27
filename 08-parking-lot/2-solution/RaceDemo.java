import java.time.Clock;
import java.util.*;
import java.util.concurrent.*;

/** 200 cars rush 50 spots through 32 gates. Every spot must be used exactly once. */
public class RaceDemo {
    public static void main(String[] args) throws Exception {
        List<Spot> spots = new ArrayList<>();
        for (int i = 1; i <= 50; i++) spots.add(new Spot("M" + i, SpotType.MEDIUM));
        ParkingLot lot = new ParkingLot(List.of(new Floor(1, spots)),
            new NearestSpotFinder(), new FlatPricing(100), Clock.systemUTC());

        ExecutorService gates = Executors.newFixedThreadPool(32);
        List<Future<String>> results = new ArrayList<>();
        for (int i = 0; i < 200; i++) {
            Vehicle v = new Vehicle("CAR-" + i, VehicleType.CAR);
            results.add(gates.submit(() -> {
                try { return lot.park(v).spot().id(); }
                catch (IllegalStateException full) { return null; }
            }));
        }
        List<String> used = new ArrayList<>();
        for (Future<String> f : results) if (f.get() != null) used.add(f.get());
        gates.shutdown();
        System.out.println("Cars parked:       " + used.size());
        System.out.println("Cars turned away:  " + (200 - used.size()));
        System.out.println("Double bookings:   " + (used.size() - new HashSet<>(used).size()));
    }
}
