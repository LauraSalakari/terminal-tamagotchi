package paw.laura.tamagotchi;

public class Main {
    public static void main(String[] args) {
        Pet pet = new Pet("Fluffy");

        Display.displayStatus(pet);
    }
}