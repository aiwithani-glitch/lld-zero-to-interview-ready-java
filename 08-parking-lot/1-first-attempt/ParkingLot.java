import java.util.*;

class ParkingLot {
    String[] bikeSpots  = new String[4];
    String[] carSpots   = new String[4];
    String[] truckSpots = new String[2];

    int park(String plate, String type) {
        if (type.equals("BIKE"))  return fill(bikeSpots, plate);
        if (type.equals("CAR"))   return fill(carSpots, plate);
        if (type.equals("TRUCK")) return fill(truckSpots, plate);
        return -1;
    }

    void exit(int spot, String type) {
        if (type.equals("BIKE"))  bikeSpots[spot]  = null;
        if (type.equals("CAR"))   carSpots[spot]   = null;
        if (type.equals("TRUCK")) truckSpots[spot] = null;
    }

    int fee(String type, int hours) {
        if (type.equals("BIKE"))  return hours * 10;
        if (type.equals("CAR"))   return hours * 20;
        if (type.equals("TRUCK")) return hours * 50;
        return 0;
    }

    private int fill(String[] spots, String plate) {
        for (int i = 0; i < spots.length; i++)
            if (spots[i] == null) { spots[i] = plate; return i; }
        return -1;
    }

    public static void main(String[] args) {
        ParkingLot lot = new ParkingLot();
        int spot = lot.park("MH12AB1234", "CAR");
        System.out.println("Parked MH12AB1234 at car spot " + spot);
        System.out.println("Fee for 3 hours: Rs " + lot.fee("CAR", 3));
        lot.exit(spot, "CAR");
        System.out.println("Exit OK");
    }
}
