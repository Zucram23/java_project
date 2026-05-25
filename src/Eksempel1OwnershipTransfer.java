// Eksempel 1 — Ownership Transfer
// I Java peger begge variabler på samme værdi i hukommelsen.
// Der er ingen compile-time fejl som i Rust.

public class Eksempel1OwnershipTransfer {
    public static void main(String[] args) {
        String s1 = "Hej verden";
        String s2 = s1; // begge variabler peger på samme værdi
        System.out.println(s2); // virker
        System.out.println(s1); // virker også - ingen fejl
    }
}
