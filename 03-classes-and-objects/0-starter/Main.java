public class Main {
    public static void main(String[] args) {
        Order first = new Order(new Customer("Kabir"));
        first.addItem("Pizza", 200, 2);
        first.addItem("Coffee", 50, 1);

        Order second = new Order(new Customer("Neel"));
        second.addItem("Coffee", 50, 1);

        System.out.println(first.bill());
        System.out.println(second.bill());

        try {
            second.addItem("Pizza", 200, 0);
        } catch (IllegalArgumentException e) {
            System.out.println("Refused: " + e.getMessage());
        }
    }
}
