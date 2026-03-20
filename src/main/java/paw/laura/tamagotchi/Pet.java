package paw.laura.tamagotchi;

public class Pet {
    // constants
    private static final int MAX_STAT = 100;
    private static final int MIN_STAT = 0;

    // fields
    private final String name;
    private int hunger;
    private int happiness;
    private int energy;
    private boolean sleeping;
    private int age;

    // constructor
    public Pet (String name) {
        this.name = name;
        this.hunger = 20;
        this.happiness = 80;
        this.energy = 80;
        this.age = 0;
    }

    // methods
    public void feed(){
        hunger = clamp(hunger - 30);
    }

    public void play(){
        happiness = clamp(happiness + 20);
        energy = clamp(energy - 20);
    }

    public void sleep() {
        energy = clamp(energy + 10);
        sleeping = true;
    }

    public void wake() {
        sleeping = false;
    }

    public void decayStats(){
        hunger = clamp(hunger + 5);
        happiness = clamp(happiness - 5);
        energy = clamp(energy - 5);
    }

    public void decayStatsAsleep(){
        hunger = clamp(hunger + 5);
        happiness = clamp(happiness - 5);
        energy = clamp(energy + 5);
    }

    public void age() {
        age++;
    }

    public String getName(){
        return name;
    }

    public int getAge() {
        return age;
    }

    public int getHunger() {
        return hunger;
    }

    public int getHappiness() {
        return happiness;
    }

    public int getEnergy() {
        return energy;
    }

    public boolean isSleeping() {
        return sleeping;
    }

    public Mood getMood() {
        if (sleeping) return Mood.TIRED;
        if (hunger > 80) return Mood.HUNGRY;
        if (energy < 20) return Mood.TIRED;
        if (happiness < 20) return Mood.MISERABLE;
        if (happiness < 40) return Mood.BORED;
        if (happiness > 80 && hunger < 30) return Mood.ECSTATIC;
        if (happiness > 60) return Mood.HAPPY;
        return Mood.CONTENT;
    }

    public String getFace() {
        return switch (getMood()) {
            case ECSTATIC  -> "(=^▽^=)";
            case HAPPY     -> "(=^-^=)";
            case CONTENT   -> "(=o-o=)";
            case BORED     -> "(¬_¬\")";
            case HUNGRY    -> "(=o_o=)";
            case TIRED     -> "(Zz-.-)";
            case MISERABLE -> "(=;_;=)";
        };
    }

    // helper methods
    public int clamp(int value) {
        return Math.max(MIN_STAT, Math.min(MAX_STAT, value));
    }
}

