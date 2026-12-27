# Parking Lot: machine coding in Java

Needs Java 16 or newer. No libraries.

| Folder | What it is |
|---|---|
| `0-starter` | Compiles, but the logic is TODO. Set a 60-minute timer and fill it in. |
| `1-first-attempt` | The version that works but is hard to change. |
| `2-solution` | The version built in the video. |
| `3-after-ev-change` | Same code after adding electric cars. Compare it with `2-solution`. |

Run any folder from inside it:

    javac *.java
    java Demo        # park, exit, fee
    java RaceDemo    # 200 cars, 50 spots, 32 gates

In `1-first-attempt`, run `java ParkingLot` instead.
`RaceDemo` should print `Double bookings: 0`. To see the bug from the video, remove the
`if` check and every `synchronized` from `Spot.java`, then run it a few times. The number changes each run.

## Follow ups to try
1. Refuse a vehicle that is already parked.
2. Handle a lost ticket.
3. Show free spots per floor.
