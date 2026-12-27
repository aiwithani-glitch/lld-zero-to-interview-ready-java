import java.util.*;

public class Splitwise {
    public static void main(String[] args) {
        Group trip = new Group();
        List<String> all = List.of("Asha", "Ravi", "Meera");
        trip.addExpense("Asha", 100_00, all, new EqualSplit());
        trip.addExpense("Ravi", 60_00, all, new ExactSplit(Map.of("Asha", 10_00L, "Ravi", 20_00L, "Meera", 30_00L)));
        System.out.println(new TreeMap<>(trip.balances()));
        System.out.println("Sum: " + trip.balances().values().stream().mapToLong(Long::longValue).sum());
        trip.settle().forEach(System.out::println);
        try { trip.addExpense("Asha", 50_00, all, new ExactSplit(Map.of("Asha", 10_00L))); }
        catch (IllegalArgumentException e) { System.out.println(e.getMessage()); }
    }
}

interface SplitStrategy {
    Map<String, Long> split(long amount, List<String> people);   // amounts in paise
}

class EqualSplit implements SplitStrategy {
    public Map<String, Long> split(long amount, List<String> people) {
        Map<String, Long> shares = new LinkedHashMap<>();
        long base = amount / people.size();
        long extra = amount % people.size();
        for (String person : people)
            shares.put(person, base + (extra-- > 0 ? 1 : 0));    // spread leftover paise
        return shares;
    }
}

class ExactSplit implements SplitStrategy {
    private final Map<String, Long> exact;
    ExactSplit(Map<String, Long> exact) { this.exact = exact; }

    public Map<String, Long> split(long amount, List<String> people) {
        long sum = exact.values().stream().mapToLong(Long::longValue).sum();
        if (sum != amount || !exact.keySet().equals(new HashSet<>(people)))
            throw new IllegalArgumentException("Shares do not match the bill");
        return exact;
    }
}

record Payment(String from, String to, long amount) { }

class Group {
    private final Map<String, Long> balance = new TreeMap<>();   // + gets back, - owes

    void addExpense(String paidBy, long amount, List<String> people, SplitStrategy strategy) {
        Map<String, Long> shares = strategy.split(amount, people);   // validates first
        balance.merge(paidBy, amount, Long::sum);
        shares.forEach((person, share) -> balance.merge(person, -share, Long::sum));
    }

    Map<String, Long> balances() { return Map.copyOf(balance); }

    // Match the biggest debtor with the biggest creditor until all are settled.
    List<Payment> settle() {
        PriorityQueue<Map.Entry<String, Long>> owes = new PriorityQueue<>(Map.Entry.comparingByValue());
        PriorityQueue<Map.Entry<String, Long>> gets = new PriorityQueue<>(
            Map.Entry.<String, Long>comparingByValue().reversed());
        balance.forEach((p, b) -> { if (b < 0) owes.add(Map.entry(p, b)); if (b > 0) gets.add(Map.entry(p, b)); });
        List<Payment> result = new ArrayList<>();
        while (!owes.isEmpty()) {
            var debtor = owes.poll();
            var creditor = gets.poll();
            long pay = Math.min(-debtor.getValue(), creditor.getValue());
            result.add(new Payment(debtor.getKey(), creditor.getKey(), pay));
            if (debtor.getValue() + pay < 0) owes.add(Map.entry(debtor.getKey(), debtor.getValue() + pay));
            if (creditor.getValue() - pay > 0) gets.add(Map.entry(creditor.getKey(), creditor.getValue() - pay));
        }
        return result;
    }
}
