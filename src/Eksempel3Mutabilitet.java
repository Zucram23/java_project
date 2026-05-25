// Eksempel 3 — Mutabilitet
// I Java er variabler som standard mutable.
// Brug 'final' for at forhindre ændringer.

public class Eksempel3Mutabilitet {
    public static void main(String[] args) {
        int x = 5;
        x = 10; // virker uden problemer - Java tillader dette som standard
        System.out.println(x);

        // Med final kan værdien ikke ændres:
        // final int y = 5;
        // y = 10; // fejl - cannot assign a value to final variable 'y'
    }
}
