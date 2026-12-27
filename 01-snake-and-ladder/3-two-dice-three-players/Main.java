import java.util.*;

public class Main {
    public static void main(String[] args) {
        Map<Integer, Integer> jumps = Map.of(4, 25, 40, 77, 62, 19, 97, 35);
        Board board = new Board(100, jumps);

        System.out.println("98 + roll 5 = " + board.move(98, 5));

        Dice dice = new TwoDice(new SingleDice(new Random(1)));
        Game game = new Game(board, dice,
            List.of(new Player("Asha"), new Player("Ravi"), new Player("Meera")));
        System.out.println("Winner: " + game.play().name);
    }
}
