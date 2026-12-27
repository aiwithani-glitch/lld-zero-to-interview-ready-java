import java.time.LocalDateTime;

record Rental(Bike bike, Customer customer, LocalDateTime start) { }
