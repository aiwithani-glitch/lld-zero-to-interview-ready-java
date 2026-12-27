class TwoDice implements Dice {
    private final Dice one;

    TwoDice(Dice one) { this.one = one; }

    public int roll() { return one.roll() + one.roll(); }
}
