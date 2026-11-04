package Dungeon;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Floor {

    private final String name;
    private final List<Room> rooms = new ArrayList<>();

    public Floor(String name) {
        this.name = name;
    }

    public void addRoom(Room room) {
        rooms.add(room);
    }

    public String getName() {
        return name;
    }

    public List<Room> getRooms() {
        return Collections.unmodifiableList(rooms);
    }
}
