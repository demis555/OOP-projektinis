package app;

import Character.Enemy;
import Character.Player;

import Dungeon.Dungeon;
import Dungeon.Floor;
import Dungeon.Room;

import Items.Item;

import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class GameController {

    private final Player player;
    private final Scanner scanner;
    private final Random random = new Random();
    private final Dungeon dungeon;

    private enum FightResult {
        VICTORY,
        DEFEAT,
        ESCAPED
    }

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

                FightResult result = fight(enemy);

                if (result == FightResult.DEFEAT) {

                    System.out.println();
                    System.out.println("+======================================+");
                    System.out.println("|               GAME OVER              |");
                    System.out.println("+======================================+");

                    return;
                }

                if (result == FightResult.ESCAPED) {

                    if (room.isBossRoom()) {

                        System.out.println(
                                "You fled from the final boss!");

                        System.out.println(
                                "The dungeon remains unconquered.");

                        return;
                    }

                    System.out.println(
                            "You escaped the encounter. No rewards gained.");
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

    private FightResult fight(Enemy enemy) {

        // Ability can only be used once per encounter.
        boolean abilityUsed = false;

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
            System.out.println("3. Special Ability");
            System.out.println("4. Use Item");
            System.out.println("5. Escape");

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

                case "3":

                    if (abilityUsed) {

                        System.out.println(
                                "You have already used your special ability!");

                        continue;
                    }

                    abilityUsed = true;

                    if (dodges(enemy.getEvasion())) {

                        System.out.println(
                                enemy.getName()
                                        + " dodges your special ability!");

                    } else {

                        player.useSpecialAbility(enemy);
                    }

                    break;

                case "4":

                    if (!useItem()) {
                        continue;
                    }

                    break;

                case "5":

                    if (tryEscape(enemy)) {
                        return FightResult.ESCAPED;
                    }

                    break;

                default:

                    System.out.println(
                            "Invalid choice. Please select 1-5.");

                    continue;
            }

            // Stop if the enemy has been defeated.
            if (!enemy.isAlive()) {
                break;
            }

            // Enemy takes its turn.
            boolean enemyHit = enemyAttack(enemy, defending);

            // 40% chance to counterattack after defending a hit.
            if (defending && enemyHit
                    && player.isAlive() && enemy.isAlive()) {

                if (random.nextInt(100) < 40) {

                    playerCounterAttack(enemy);

                } else {

                    System.out.println(
                            player.getName()
                                    + " fails to find an opening!");
                }
            }
        }

        // Check whether the player survived.
        if (!player.isAlive()) {

            System.out.println(
                    player.getName() + " has fallen!");

            return FightResult.DEFEAT;
        }

        // Enemy defeated.
        System.out.println();
        System.out.println(enemy.getName() + " has been defeated!");

        int goldEarned = enemy.getGoldReward();

        player.addGold(goldEarned);

        System.out.println(
                "You received " + goldEarned + " gold!");

        return FightResult.VICTORY;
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

    private boolean enemyAttack(Enemy enemy, boolean defending) {

        if (dodges(player.getEvasion())) {

            System.out.println(
                    player.getName() + " evades the attack!");

            return false;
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

        return true;
    }

    private void playerCounterAttack(Enemy enemy) {

        int damage = Math.max(
                1, (player.getAttack() - enemy.getDefense()) / 2);

        enemy.takeDamage(damage);

        System.out.println(player.getName()
                + " counterattacks for " + damage + " damage!");
    }

    private boolean useItem() {

        List<Item> items = player.getInventory().getItems();

        if (items.isEmpty()) {

            System.out.println("Your inventory is empty!");

            return false;
        }

        System.out.println();
        System.out.println("----------- INVENTORY -----------");

        for (int i = 0; i < items.size(); i++) {

            System.out.println(
                    (i + 1) + ". " + items.get(i).getName());
        }

        System.out.println("0. Cancel");
        System.out.print("Choose an item: ");

        String input = scanner.nextLine().trim();

        int choice;

        try {

            choice = Integer.parseInt(input);

        } catch (NumberFormatException e) {

            System.out.println("Invalid selection!");

            return false;
        }

        if (choice == 0) {
            return false;
        }

        if (choice < 1 || choice > items.size()) {

            System.out.println("Invalid selection!");

            return false;
        }

        boolean used = player.getInventory()
                .useItem(choice - 1, player);

        if (!used) {

            System.out.println(
                    "You cannot use that item right now!");

            return false;
        }

        return true;
    }

    private boolean tryEscape(Enemy enemy) {

        System.out.println(
                player.getName() + " attempts to escape!");

        if (random.nextInt(100) < 50) {

            System.out.println("Escape successful!");

            return true;
        }

        System.out.println(
                "Escape failed! " + enemy.getName()
                        + " blocks your way!");

        return false;
    }

    private boolean dodges(int evasion) {

        return random.nextInt(100) < evasion;
    }
}