import java.time.Instant;

record Ticket(String id, Vehicle vehicle, Spot spot, Instant entryTime) { }
