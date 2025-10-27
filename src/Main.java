import java.util.Scanner;
// Importerer Scanner-klassen, så vi kan læse input fra brugeren i konsollen.

public class Main {
    public static void main(String[] args) {
        // Opretter et nyt Salon-objekt (vores "forretning" med alle funktioner)
        Salon salon = new Salon();

        // Scanner bruges til at læse hvad brugeren skriver i konsollen
        Scanner scanner = new Scanner(System.in);

        int valg; // variabel til at gemme brugerens valg i menuen

        // Do-while løkke kører menuen igen og igen, indtil brugeren vælger at afslutte
        do {
            // Viser menuen på skærmen
            System.out.println("\n=== HARRY'S SALON ===");
            System.out.println("1. Book tid");
            System.out.println("2. Se ledige tider");
            System.out.println("3. Slet booking");
            System.out.println("4. Registrér betaling");
            System.out.println("5. Revisor opslag");
            System.out.println("6. Afslut");
            System.out.print("Vælg: ");

            // Her læser vi det tal brugeren skriver (valg fra menu)
            valg = scanner.nextInt();
            scanner.nextLine(); // rydder scanner-bufferen, så vi ikke springer input over

            // Switch bestemmer hvad programmet skal gøre ud fra brugerens valg
            switch (valg) {
                case 1:
                    // Hvis brugeren vælger 1 → kalder metoden bookTid i Salon-klassen
                    salon.bookTid(scanner);
                    break;

                case 2:
                    // Hvis brugeren vælger 2 → viser ledige tider
                    salon.visLedigeTider(scanner);
                    break;

                case 3:
                    // Hvis brugeren vælger 3 → fjerner en booking
                    salon.sletBooking(scanner);
                    break;

                case 4:
                    // Hvis brugeren vælger 4 → registrerer betaling for en booking
                    salon.registrerBetaling(scanner);
                    break;

                case 5:
                    // Hvis brugeren vælger 5 → viser rapport for revisoren (dagens bookinger og totalbeløb)
                    salon.revisorOpslag(scanner);
                    break;

                case 6:
                    // Hvis brugeren vælger 6 → afslutter programmet
                    System.out.println("Farvel 👋");
                    break;

                default:
                    // Hvis brugeren skriver et tal der ikke findes i menuen
                    System.out.println("Ugyldigt valg. Prøv igen.");
            }

        } while (valg != 6);
        // Programmet kører i loop indtil valg == 6 (afslut)
    }
}
