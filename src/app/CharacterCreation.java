package app;

import Character.Archer;
import Character.Paladin;
import Character.Player;
import Character.Sorcerer;
import Character.Warrior;

import java.util.Arrays;
import java.util.List;
import java.util.Scanner;
import java.util.function.Function;

public class CharacterCreation {

    // One entry per playable class. To add a class, add one line to OPTIONS.
    private static class ClassOption {

        private final String name;
        private final Function<String, Player> factory;

        ClassOption(String name, Function<String, Player> factory) {
            this.name = name;
            this.factory = factory;
        }
    }

    private static final List<ClassOption> OPTIONS = Arrays.asList(
            new ClassOption("Warrior", Warrior::new),
            new ClassOption("Sorcerer", Sorcerer::new),
            new ClassOption("Archer", Archer::new),
            new ClassOption("Paladin", Paladin::new)
    );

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

            printClassTable();

            System.out.print("\nChoose your class [1-" + OPTIONS.size() + "]: ");

            String input = scanner.nextLine().trim();

            int choice = parseChoice(input);

            if (choice >= 1 && choice <= OPTIONS.size()) {
                return OPTIONS.get(choice - 1).factory.apply(name);
            }

            System.out.println();
            System.out.println("+--------------------------------------+");
            System.out.println("| Invalid choice! Please select 1-" + OPTIONS.size() + ".   |");
            System.out.println("+--------------------------------------+");
        }
    }

    private void printClassTable() {

        System.out.println();
        System.out.println("+-----+------------+-----+-----+-----+-----+");
        System.out.printf("| %-3s | %-10s | %3s | %3s | %3s | %3s |%n",
                "No.", "CLASS", "HP", "ATK", "DEF", "EVA");
        System.out.println("+-----+------------+-----+-----+-----+-----+");

        for (int i = 0; i < OPTIONS.size(); i++) {

            ClassOption option = OPTIONS.get(i);

            // Stats come from the class itself, so they are never out of sync.
            Player sample = option.factory.apply("");

            System.out.printf("| %-3d | %-10s | %3d | %3d | %3d | %2d%% |%n",
                    i + 1,
                    option.name,
                    sample.getMaxHealth(),
                    sample.getAttack(),
                    sample.getDefense(),
                    sample.getEvasion());
        }

        System.out.println("+-----+------------+-----+-----+-----+-----+");
        System.out.println("HP = Health | ATK = Attack | DEF = Defense | EVA = Evasion");
    }

    private int parseChoice(String input) {
        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}