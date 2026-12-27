import java.util.Map;

class Board {
    private final int size;
    private final Map<Integer, Integer> jumps;   // from -> to

    Board(int size, Map<Integer, Integer> jumps) {
        this.size = size;
        this.jumps = jumps;
    }

    int move(int from, int roll) {
        int next = from + roll;
        if (next > size) return from;            // too far: stay
        return jumps.getOrDefault(next, next);   // snake or ladder
    }

    boolean isLast(int square) { return square == size; }
}
