package paw.laura.tamagotchi.loop;

import paw.laura.tamagotchi.Pet;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class DecayLoop {
    private final Pet pet;
    private final ScheduledExecutorService scheduler;

    public DecayLoop(Pet pet) {
        this.pet = pet;
        this.scheduler = Executors.newSingleThreadScheduledExecutor();
    }

    public void start() {
        // the decay loop ticks every 30 seconds
        scheduler.scheduleAtFixedRate(this::tick, 0, 10, TimeUnit.SECONDS);
    }

    public void stop(){
        scheduler.shutdown();
    }

    private void tick() {
        pet.age();
        if (pet.isSleeping()) {
            pet.decayStatsAsleep();
        } else {
            pet.decayStats();
        }
    }

}
