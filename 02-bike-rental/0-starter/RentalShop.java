import java.time.LocalDateTime;
import java.util.List;

class RentalShop {
    // Rule: 2 bikes per customer at one time.
    RentalShop(List<Bike> bikes, PricePolicy pricePolicy) { }   // TODO

    // TODO: 1) check the limit  2) find a free bike  3) create the rental
    //       Throw IllegalStateException if a rule stops it.
    Rental rent(String model, Customer customer, LocalDateTime now) { throw new UnsupportedOperationException("TODO"); }

    // TODO: 1) remove the rental  2) ask the price policy
    long giveBack(String bikeId, LocalDateTime now) { throw new UnsupportedOperationException("TODO"); }
}
