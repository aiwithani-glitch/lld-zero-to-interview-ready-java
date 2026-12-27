public class Main {
    public static void main(String[] args) {
        Order a = new Order();
        a.customer = "Kabir";
        a.total = 450;

        Order b = a;
        b.total = 900;
        System.out.println(a.total);

        a.total = -500;
        System.out.println(a.total);
    }
}
