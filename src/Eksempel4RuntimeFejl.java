// Eksempel 4 — Runtime fejl (NullPointerException)
// I Java opdages null-referencer først når programmet kører.
// Dette kan i værste fald crashe et system i produktion.

public class Eksempel4RuntimeFejl {
    static String reference;

    public static void main(String[] args) {
        // Del 1: Garbage collector håndterer scope automatisk
        opretReference();
        System.out.println(reference);

        // Del 2: NullPointerException opstår ved runtime
        String s = null;
        System.out.println(s.length()); // NullPointerException ved runtime!
    }

    static void opretReference() {
        String s = "Hej verden";
        reference = s;
    }
}
