import java.time.LocalDateTime;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Model glide = new Model("Glide", 50);
        List<Bike> bikes = List.of(new Bike("B1", glide), new Bike("B2", glide));
        PricePolicy policy = new CappedPrice(new HourlyPrice(), 500);
        RentalShop shop = new RentalShop(bikes, policy);

        LocalDateTime start = LocalDateTime.of(2027, 1, 4, 9, 0);
        rent(shop, "Asha", start);
        rent(shop, "Ravi", start);
        rent(shop, "Meera", start);

        System.out.println("Asha, 4 hours  -> Rs " + shop.giveBack("B1", start.plusHours(4)));
        System.out.println("Ravi, 20 hours -> Rs " + shop.giveBack("B2", start.plusHours(20)));

        LocalDateTime nextDay = start.plusDays(1);
        rent(shop, "Asha", nextDay);
        rent(shop, "Asha", nextDay);
        rent(shop, "Asha", nextDay);
    }

    static void rent(RentalShop shop, String name, LocalDateTime now) {
        try {
            Rental rental = shop.rent("Glide", new Customer(name), now);
            System.out.println(name + " -> bike " + rental.bike().id());
        } catch (IllegalStateException e) {
            System.out.println(name + " -> " + e.getMessage());
        }
    }
}
