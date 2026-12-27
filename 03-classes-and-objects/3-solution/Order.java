import java.util.ArrayList;
import java.util.List;

class Order {
    private final Customer customer;
    private final List<OrderItem> items = new ArrayList<>();

    Order(Customer customer) {
        this.customer = customer;
    }

    public void addItem(String dish, int price, int quantity) {
        if (quantity <= 0)
            throw new IllegalArgumentException("Quantity must be 1 or more");
        items.add(new OrderItem(dish, price, quantity));
    }

    public int total() {
        int sum = 0;
        for (OrderItem item : items)
            sum += item.price() * item.quantity();
        return sum;
    }

    public String bill() {
        return customer.name() + " pays Rs " + total();
    }
}
