package Dungeon;

import Character.*;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class Dungeon {

    private final List<Floor> floors = new ArrayList<>();
    private final Random random = new Random();

    public Dungeon() {

        for (int floorNumber = 1; floorNumber <= 3; floorNumber++) {

            Floor floor = new Floor("Floor " + floorNumber);

            int roomCount = random.nextInt(3) + 2;

            for (int i = 0; i < roomCount; i++) {
                Enemy enemy = createRandomEnemy(floorNumber);

                floor.addRoom(new Room(enemy, false));
            }

            if (floorNumber == 3) {
                floor.addRoom(
                        new Room(new TyphonicWyrm(), true)
                );
            }

            floors.add(floor);
        }
    }

    private Enemy createRandomEnemy(int floorNumber) {

        if (floorNumber == 1) {
            if (random.nextBoolean()) {
                return new Skeleton();
            } else {
                return new Frosthound();
            }
        }

        if (floorNumber == 2) {
            switch (random.nextInt(3)) {
                case 0:
                    return new Skeleton();
                case 1:
                    return new Frosthound();
                default:
                    return new UndeadKnight();
            }
        }

        switch (random.nextInt(3)) {
            case 0:
                return new Frosthound();
            case 1:
                return new UndeadKnight();
            default:
                return new Sentinel();
        }
    }

    public List<Floor> getFloors() {
        return Collections.unmodifiableList(floors);
    }
}