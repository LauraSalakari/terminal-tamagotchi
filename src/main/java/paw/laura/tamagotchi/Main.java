package paw.laura.tamagotchi;

import paw.laura.tamagotchi.command.CommandHandler;
import paw.laura.tamagotchi.loop.DecayLoop;

public class Main {
    public static void main(String[] args) {
        Pet pet = new Pet("Fluffy");
        DecayLoop decayLoop = new DecayLoop(pet);

        decayLoop.start();
        new CommandHandler(pet).start();
        decayLoop.stop();
    }
}