class Spot {
    private final String id;
    private final SpotType type;
    private Vehicle vehicle;              // null means free

    Spot(String id, SpotType type) {
        this.id = id;
        this.type = type;
    }

    synchronized boolean tryPark(Vehicle v) {
        if (vehicle != null) return false;
        vehicle = v;
        return true;
    }

    synchronized void release()   { vehicle = null; }
    synchronized boolean isFree() { return vehicle == null; }

    String id()     { return id; }
    SpotType type() { return type; }
}
