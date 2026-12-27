class Order {
    // TODO: two private fields: one customer, and a list of items

    Order(Customer customer) { }   // TODO: keep the customer

    // TODO: refuse a quantity of 0 or less, then add the item to the list
    public void addItem(String dish, int price, int quantity) { throw new UnsupportedOperationException("TODO"); }

    // TODO: price x quantity for every item, added together
    public int total() { throw new UnsupportedOperationException("TODO"); }

    // TODO: for example "Kabir pays Rs 450"
    public String bill() { throw new UnsupportedOperationException("TODO"); }
}
