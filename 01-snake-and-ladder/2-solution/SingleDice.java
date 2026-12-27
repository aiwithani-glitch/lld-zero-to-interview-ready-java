import java.util.Random;

class SingleDice implements Dice {
    private final Random random;

    SingleDice(Random random) { this.random = random; }

    public int roll() { return random.nextInt(6) + 1; }
}
