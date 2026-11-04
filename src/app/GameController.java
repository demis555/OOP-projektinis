package app;

import Character.Enemy;
import Character.Player;
import Dungeon.Dungeon;
import Dungeon.Floor;
import Dungeon.Room;

import java.util.Random;
import java.util.Scanner;

public class GameController {

    private final Player player;
    private final Scanner scanner;
    private final Random random = new Random();
    private final Dungeon dungeon;

    public GameController(Player player, Scanner scanner) {
        this.player = player;
        this.scanner = scanner;
        this.dungeon = new Dungeon();
    }

    public void startGame() {

        System.out.println();
        System.out.println("+======================================+");
        System.out.println("|              DUNGEON RPG             |");
        System.out.println("|          THE DUNGEON BEGINS          |");
        System.out.println("+======================================+");

        for (Floor floor : dungeon.getFloors()) {

            System.out.println();
            System.out.println("========================================");
            System.out.println("Entering: " + floor.getName());
            System.out.println("========================================");

            int roomNumber = 1;

            for (Room room : floor.getRooms()) {

                Enemy enemy = room.getEnemy();

                System.out.println();
                System.out.println("----------------------------------------");
                System.out.println("Room " + roomNumber);
                System.out.println("----------------------------------------");

                if (room.isBossRoom()) {
                    System.out.println("!!! THE FINAL BOSS AWAKENS !!!");
                }

                System.out.println(enemy.getName() + " appears!");

                if (!fight(enemy)) {
                    System.out.println();
                    System.out.println("+======================================+");
                    System.out.println("|               GAME OVER              |");
                    System.out.println("+======================================+");
                    return;
                }

                roomNumber++;
            }

            System.out.println();
            System.out.println("You have cleared " + floor.getName() + "!");
        }

        System.out.println();
        System.out.println("+======================================+");
        System.out.println("|               VICTORY!               |");
        System.out.println("|       THE TYPHONIC WYRM IS DEAD      |");
        System.out.println("+======================================+");
    }

    private boolean fight(Enemy enemy) {

        while (player.isAlive() && enemy.isAlive()) {

            System.out.println();
            System.out.println("----------------------------------------");
            System.out.println(player.getName()
                    + " HP: " + player.getHealth()
                    + "/" + player.getMaxHealth());

            System.out.println(enemy.getName()
                    + " HP: " + enemy.getHealth()
                    + "/" + enemy.getMaxHealth());

            System.out.println("----------------------------------------");
            System.out.println("1. Attack");
            System.out.println("2. Defend");
            System.out.print("Choose your action: ");

            String choice = scanner.nextLine().trim();

            boolean defending = false;

            switch (choice) {

                case "1":
                    playerAttack(enemy);
                    break;

                case "2":
                    defending = true;
                    System.out.println(
                            player.getName() + " prepares to defend!");
                    break;

                default:
                    System.out.println(
                            "Invalid choice. Please select 1 or 2.");
                    continue;
            }

            if (!enemy.isAlive()) {
                break;
            }

            enemyAttack(enemy, defending);
        }

        if (!player.isAlive()) {
            System.out.println(player.getName() + " has fallen!");
            return false;
        }

        System.out.println();
        System.out.println(enemy.getName() + " has been defeated!");

        int goldEarned = enemy.getGoldReward();

        player.addGold(goldEarned);

        System.out.println("You received " + goldEarned + " gold!");

        return true;
    }

    private void playerAttack(Enemy enemy) {

        if (dodges(enemy.getEvasion())) {
            System.out.println(
                    enemy.getName() + " dodges your attack!");
            return;
        }

        int damage = Math.max(
                1, player.getAttack() - enemy.getDefense());

        enemy.takeDamage(damage);

        System.out.println(player.getName()
                + " deals " + damage + " damage to "
                + enemy.getName() + "!");
    }

    private void enemyAttack(Enemy enemy, boolean defending) {

        if (dodges(player.getEvasion())) {
            System.out.println(
                    player.getName() + " evades the attack!");
            return;
        }

        int damage = Math.max(
                1, enemy.getAttack() - player.getDefense());

        if (defending) {
            damage = (damage + 1) / 2;
        }

        player.takeDamage(damage);

        System.out.println(enemy.getName()
                + " deals " + damage + " damage to "
                + player.getName() + "!");
    }

    private boolean dodges(int evasion) {
        return random.nextInt(100) < evasion;
    }
}