// Eksempel 2 — Borrowing
// I Java sendes objekter automatisk som referencer.
// Der er ingen eksplicit kontrol over om det er et lån eller ejerskabsoverdragelse.

public class Eksempel2Borrowing {
    public static void main(String[] args) {
        String s1 = "Hej verden";
        int laengde = beregnLaengde(s1); // Java sender en reference automatisk
        System.out.println("'" + s1 + "' har " + laengde + " tegn");
    }

    static int beregnLaengde(String s) {
        return s.length();
    }
}
