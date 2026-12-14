import Character.Player;
import Dungeon.Dungeon;
import Items.HealingPotion;
import app.CharacterCreation;
import app.CombatSystem;
import app.GameController;

import java.util.Random;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        try {
            // Create the player.
            CharacterCreation menu = new CharacterCreation(scanner);

            Player player = menu.createPlayer();

            // Starting inventory
            player.getInventory().addItem(new HealingPotion());
            player.getInventory().addItem(new HealingPotion());

            // Display the character's stats.
            System.out.println();

            printBorder();
            printRow("CHARACTER CREATED");
            printBorder();

            printRow("Welcome, " + player.getName() + "!");
            printRow("Class: " + player.getClassName());

            printBorder();
            printRow("CHARACTER STATS");
            printBorder();

            printRow("Health:  " + player.getHealth());
            printRow("Attack:  " + player.getAttack());
            printRow("Defense: " + player.getDefense());
            printRow("Evasion: " + player.getEvasion() + "%");
            printRow("Gold: " + player.getGold());

            printBorder();

            System.out.println();
            System.out.println("Your adventure begins...");

            // Start the dungeon.
            GameController game = new GameController(
                    player,
                    scanner,
                    new Dungeon(random),
                    new CombatSystem(random));

            game.startGame();

        } finally {
            scanner.close();
        }
    }

    private static void printBorder() {
        System.out.println("+======================================+");
    }

    private static void printRow(String text) {
        System.out.printf("| %-36s |%n", text);
    }
}