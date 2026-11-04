package app;

import Character.*;
import java.util.Scanner;

public class CharacterCreation {

    private final Scanner scanner;

    public CharacterCreation(Scanner scanner) {
        this.scanner = scanner;
    }

    public Player createPlayer() {

        System.out.println();
        System.out.println("+======================================+");
        System.out.println("|              DUNGEON RPG             |");
        System.out.println("|          CHARACTER CREATION          |");
        System.out.println("+======================================+");

        System.out.print("Enter your character's name: ");
        String name = scanner.nextLine().trim();

        while (true) {

            System.out.println();
            System.out.println("+-----+------------+-----+-----+-----+-----+");
            System.out.printf("| %-3s | %-10s | %3s | %3s | %3s | %3s |%n",
                    "No.", "CLASS", "HP", "ATK", "DEF", "EVA");
            System.out.println("+-----+------------+-----+-----+-----+-----+");

            System.out.printf("| %-3s | %-10s | %3d | %3d | %3d | %2d%% |%n",
                    "1", "Warrior", 120, 20, 10, 10);

            System.out.printf("| %-3s | %-10s | %3d | %3d | %3d | %2d%% |%n",
                    "2", "Sorcerer", 80, 30, 5, 15);

            System.out.printf("| %-3s | %-10s | %3d | %3d | %3d | %2d%% |%n",
                    "3", "Archer", 90, 25, 6, 25);

            System.out.printf("| %-3s | %-10s | %3d | %3d | %3d | %2d%% |%n",
                    "4", "Paladin", 130, 18, 14, 8);

            System.out.println("+-----+------------+-----+-----+-----+-----+");
            System.out.println("HP = Health | ATK = Attack | DEF = Defense | EVA = Evasion");

            System.out.print("\nChoose your class [1-4]: ");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    return new Warrior(name);

                case "2":
                    return new Sorcerer(name);

                case "3":
                    return new Archer(name);

                case "4":
                    return new Paladin(name);

                default:
                    System.out.println();
                    System.out.println("+--------------------------------------+");
                    System.out.println("| Invalid choice! Please select 1-4.   |");
                    System.out.println("+--------------------------------------+");
            }
        }
    }
}