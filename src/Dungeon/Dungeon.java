package Dungeon;

import Character.Enemy;
import Character.Frosthound;
import Character.Sentinel;
import Character.Skeleton;
import Character.TyphonicWyrm;
import Character.UndeadKnight;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import java.util.function.Supplier;


// A randomly generated dungeon.

public class Dungeon implements DungeonLayout {

    private static final int FLOOR_COUNT = 3;

    private final List<Floor> floors = new ArrayList<>();
    private final Random random;

    // Which enemies can spawn on each floor (index 0 = floor 1).
    // To add a new enemy, just add one line here.
    private final List<List<Supplier<Enemy>>> spawnsPerFloor = new ArrayList<>();

    public Dungeon(Random random) {

        this.random = random;

        spawnsPerFloor.add(Arrays.<Supplier<Enemy>>asList(
                Skeleton::new, Frosthound::new));

        spawnsPerFloor.add(Arrays.<Supplier<Enemy>>asList(
                Skeleton::new, Frosthound::new, UndeadKnight::new));

        spawnsPerFloor.add(Arrays.<Supplier<Enemy>>asList(
                Frosthound::new, UndeadKnight::new, Sentinel::new));

        buildFloors();
    }

    private void buildFloors() {

        for (int floorNumber = 1; floorNumber <= FLOOR_COUNT; floorNumber++) {

            Floor floor = new Floor("Floor " + floorNumber);

            int roomCount = random.nextInt(3) + 2;

            for (int i = 0; i < roomCount; i++) {
                floor.addRoom(new Room(createRandomEnemy(floorNumber), false));
            }

            if (floorNumber == FLOOR_COUNT) {
                floor.addRoom(new Room(new TyphonicWyrm(), true));
            }

            floors.add(floor);
        }
    }

    private Enemy createRandomEnemy(int floorNumber) {

        List<Supplier<Enemy>> spawns = spawnsPerFloor.get(floorNumber - 1);

        return spawns.get(random.nextInt(spawns.size())).get();
    }

    @Override
    public List<Floor> getFloors() {
        return Collections.unmodifiableList(floors);
    }
}