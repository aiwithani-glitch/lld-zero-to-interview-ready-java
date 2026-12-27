import java.util.*;

public class Main {
    public static void main(String[] args) {
        int p1 = 0, p2 = 0, turn = 1;
        while (true) {
            int d = (int) (Math.random() * 6) + 1;
            if (turn == 1) {
                if (p1 + d <= 100) p1 = p1 + d;
                if (p1 == 4) p1 = 25;
                if (p1 == 40) p1 = 77;
                if (p1 == 62) p1 = 19;
                if (p1 == 97) p1 = 35;
                System.out.println("Player 1 is on " + p1);
                if (p1 == 100) { System.out.println("Player 1 wins"); break; }
                turn = 2;
            } else {
                if (p2 + d <= 100) p2 = p2 + d;
                if (p2 == 4) p2 = 25;
                if (p2 == 40) p2 = 77;
                if (p2 == 62) p2 = 19;
                if (p2 == 97) p2 = 35;
                System.out.println("Player 2 is on " + p2);
                if (p2 == 100) { System.out.println("Player 2 wins"); break; }
                turn = 1;
            }
        }
    }
}
