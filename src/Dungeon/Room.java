package Dungeon;

import Character.Enemy;

public class Room {

    private final Enemy enemy;
    private final boolean bossRoom;

    public Room(Enemy enemy, boolean bossRoom) {
        this.enemy = enemy;
        this.bossRoom = bossRoom;
    }

    public Enemy getEnemy() {
        return enemy;
    }

    public boolean isBossRoom() {
        return bossRoom;
    }
}