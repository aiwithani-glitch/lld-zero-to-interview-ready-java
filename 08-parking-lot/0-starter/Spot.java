class Spot {
    private final String id;
    private final SpotType type;
    private Vehicle vehicle;              // null means free

    Spot(String id, SpotType type) {
        this.id = id;
        this.type = type;
    }

    // TODO: return false if taken, otherwise take the spot. Two gates may call this at once!
    boolean tryPark(Vehicle v) { throw new UnsupportedOperationException("TODO"); }

    void release()   { throw new UnsupportedOperationException("TODO"); }
    boolean isFree() { throw new UnsupportedOperationException("TODO"); }

    String id()     { return id; }
    SpotType type() { return type; }
}
