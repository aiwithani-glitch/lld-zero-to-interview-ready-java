import java.time.LocalDateTime;
import java.util.*;

class RentalShop {
    private static final int MAX_BIKES = 2;

    private final List<Bike> bikes;
    private final PricePolicy pricePolicy;
    private final Map<String, Rental> rentals = new HashMap<>();   // bike id -> rental

    RentalShop(List<Bike> bikes, PricePolicy pricePolicy) {
        this.bikes = bikes;
        this.pricePolicy = pricePolicy;
    }

    Rental rent(String model, Customer customer, LocalDateTime now) {
        checkLimit(customer);
        Bike bike = findFreeBike(model);
        Rental rental = new Rental(bike, customer, now);
        rentals.put(bike.id(), rental);
        return rental;
    }

    long giveBack(String bikeId, LocalDateTime now) {
        Rental rental = rentals.remove(bikeId);
        if (rental == null)
            throw new IllegalArgumentException("Not rented");
        return pricePolicy.price(rental, now);
    }

    private void checkLimit(Customer customer) {
        long active = rentals.values().stream()
            .filter(rental -> rental.customer().equals(customer)).count();
        if (active >= MAX_BIKES)
            throw new IllegalStateException("Limit reached for " + customer.name());
    }

    private Bike findFreeBike(String model) {
        for (Bike bike : bikes)
            if (bike.model().name().equals(model) && !rentals.containsKey(bike.id()))
                return bike;
        throw new IllegalStateException("No free " + model);
    }
}
