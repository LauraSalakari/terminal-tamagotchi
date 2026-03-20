package paw.laura.tamagotchi.display;

import paw.laura.tamagotchi.Pet;
import paw.laura.tamagotchi.ai.QuipGenerator;

public class Display {
    // Box chars: ╔ ╗ ╚ ╝ ║ ═ ╠ ╣ ╦ ╩ ╬
    public static void displayStatus (Pet pet) {
        clearScreen();

        String border = "═".repeat(32);
        String quip = QuipGenerator.generateQuip(pet);

        System.out.println("╔" + border + "╗");
        System.out.printf("║  %-28s  ║%n", pet.getName() + "   (Age: " + pet.getAge() + ")");
        System.out.println("║" + " ".repeat(32) + "║");
        System.out.printf("║  %-28s  ║%n", "        " + pet.getFace());
        System.out.println("║" + " ".repeat(32) + "║");
        printStat("Hunger", pet.getHunger(), 32);
        printStat("Happiness", pet.getHappiness(), 32);
        printStat("Energy", pet.getEnergy(), 32);
        System.out.println("╚" + border + "╝");
        System.out.println(quip);
    }

    private static void printStat(String label, int value, int width){
        System.out.printf("║  %-10s [%s] %3d%%  ║%n", label, bar(value), value);
    }

    private static void clearScreen(){
        // might not work in the intellij run console
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }

    private static String bar (int value){
        int filled = (int)Math.round((double) value / 10); // this seems a bit of an ugly way to cast things
        return "█".repeat(filled) + "░".repeat(10 - filled);
    }

    private Display() {}  // prevent instantiation
}

