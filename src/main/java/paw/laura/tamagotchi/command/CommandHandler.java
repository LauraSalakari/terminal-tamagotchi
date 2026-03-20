package paw.laura.tamagotchi.command;

import paw.laura.tamagotchi.Pet;
import java.util.Map;
import java.util.Scanner;
import static paw.laura.tamagotchi.display.Display.displayStatus;

public class CommandHandler {

    private final Pet pet;
    private final Map<String, Runnable> commands;
    private boolean running = true;

    public CommandHandler(Pet pet){
        this.pet = pet;
        this.commands = Map.of(
                "feed", pet::feed, // equal to () -> pet.feed()
                "play", pet::play,
                "sleep", pet::sleep,
                "wake", pet::wake,
                "status", () -> displayStatus(pet),
                "quit", () -> running = false
        );
    }

    public void start() {
        Scanner scanner = new Scanner(System.in);

        while (running){
            displayStatus(pet);
            System.out.println("> ");
            String input = scanner.nextLine().trim().toLowerCase();

            Runnable command = commands.get(input);
            if (command != null) {
                command.run();
            } else {
                System.out.println("Unknown command. Try feed, play, sleep, wake, status, or quite.");
            }
        }
    }
}
