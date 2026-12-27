import java.util.*;

class Game {
    private final Board board;
    private final Dice dice;
    private final Queue<Player> players;

    Game(Board board, Dice dice, List<Player> players) {
        this.board = board;
        this.dice = dice;
        this.players = new ArrayDeque<>(players);
    }

    Player play() {
        while (true) {
            Player p = players.poll();
            p.position = board.move(p.position, dice.roll());
            System.out.println(p.name + " -> " + p.position);
            if (board.isLast(p.position)) return p;
            players.add(p);
        }
    }
}
