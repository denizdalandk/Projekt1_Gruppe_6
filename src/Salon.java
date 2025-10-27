import java.util.*;
// Importerer alle nødvendige Java-klasser:
// ArrayList, List, Scanner, Iterator, osv.

public class Salon {

    // Liste til at gemme ALLE bookinger i systemet
    private ArrayList<Booking> bookinger = new ArrayList<>();

    // Liste med faste åbningstider (hver time fra 10:00 til 18:00)
    private List<String> aabningstider = Arrays.asList(
            "10:00", "11:00", "12:00", "13:00", "14:00", "15:00", "16:00", "17:00", "18:00"
    );

    // ===  BOOK EN TID ===
    public void bookTid(Scanner scanner) {
        // Her indtaster brugeren kundens oplysninger
        System.out.print("Kundens navn: ");
        String navn = scanner.nextLine();
        System.out.print("Telefonnummer: ");
        String tlf = scanner.nextLine();
        System.out.print("Email (valgfrit): ");
        String email = scanner.nextLine();

        // Dato for bookingen
        System.out.print("Dato (fx 2025-10-21): ");
        String dato = scanner.nextLine();

        // Finder ledige tider på den valgte dato
        List<String> ledige = hentLedigeTider(dato);
        if (ledige.isEmpty()) {
            // Hvis ingen tider er ledige, stopper vi her
            System.out.println(" Ingen ledige tider denne dag.");
            return;
        }

        // Viser brugeren de ledige tider
        System.out.println("Ledige tider: " + ledige);
        System.out.print("Vælg tidspunkt: ");
        String tid = scanner.nextLine();

        // Tjekker om det valgte tidspunkt faktisk er ledigt
        if (!ledige.contains(tid)) {
            System.out.println(" Tidspunktet er ikke ledigt. Booking afbrudt.");
            return;
        }

        // Opretter kunde og booking, og tilføjer den til listen
        Customer kunde = new Customer(navn, tlf, email);
        Booking nyBooking = new Booking(kunde, dato, tid);
        bookinger.add(nyBooking);

        // Bekræftelse til brugeren
        System.out.println("✅ Booking oprettet for " + kunde.getNavn() + " den " + dato + " kl. " + tid);
    }

    // ===  VIS LEDIGE TIDER ===
    public void visLedigeTider(Scanner scanner) {
        System.out.print("Indtast dato (fx 2025-10-21): ");
        String dato = scanner.nextLine();
        List<String> ledige = hentLedigeTider(dato);

        // Viser de tider, der ikke er booket
        if (ledige.isEmpty()) {
            System.out.println("Ingen ledige tider den dag.");
        } else {
            System.out.println("Ledige tider: " + ledige);
        }
    }

    // === SLET BOOKING ===
    public void sletBooking(Scanner scanner) {
        System.out.print("Indtast kundens navn for at slette: ");
        String navn = scanner.nextLine();

        boolean fundet = false;

        // Vi bruger en iterator, så vi kan slette elementer mens vi gennemgår listen
        Iterator<Booking> it = bookinger.iterator();
        while (it.hasNext()) {
            Booking b = it.next();
            if (b.getKunde().getNavn().equalsIgnoreCase(navn)) {
                // Hvis vi finder en booking med det navn → slet den
                it.remove();
                System.out.println("🗑️ Booking slettet for " + navn);
                fundet = true;
                break;
            }
        }

        if (!fundet) {
            System.out.println("Ingen booking fundet for navnet: " + navn);
        }
    }

    // ===  REGISTRER BETALING ===
    public void registrerBetaling(Scanner scanner) {
        System.out.print("Indtast kundens navn: ");
        String navn = scanner.nextLine();

        Booking fundetBooking = null;

        // Finder den booking, der passer til navnet
        for (Booking b : bookinger) {
            if (b.getKunde().getNavn().equalsIgnoreCase(navn)) {
                fundetBooking = b;
                break;
            }
        }

        if (fundetBooking == null) {
            System.out.println("❌ Ingen booking fundet for " + navn);
            return;
        }

        // Bruger indtaster beløbet, og det bliver gemt på bookingen
        System.out.print("Indtast beløb: ");
        double beloeb = scanner.nextDouble();
        scanner.nextLine(); // rydder buffer

        fundetBooking.setBeloeb(beloeb);
        fundetBooking.setBetalt(true);

        System.out.println("✅ Betaling registreret for " + navn + " – " + beloeb + " kr.");
    }

    // ===  REVISOR OPSLAG ===
    public void revisorOpslag(Scanner scanner) {
        System.out.print("Indtast dato (fx 2025-10-21): ");
        String dato = scanner.nextLine();

        double total = 0;
        boolean fundetNoget = false;

        // Gennemgår alle bookinger og viser dem for den valgte dato
        for (Booking b : bookinger) {
            if (b.getDato().equals(dato)) {
                System.out.println(b);
                total += b.getBeloeb();
                fundetNoget = true;
            }
        }

        if (!fundetNoget) {
            System.out.println("Ingen bookinger fundet den dag.");
        } else {
            System.out.println("💰 Total beløb: " + total + " kr.");
        }
    }

    // === LEDIGE TIDER (HJÆLPEMETODE) ===
    private List<String> hentLedigeTider(String dato) {
        // Starter med at kopiere alle åbningstider
        List<String> ledige = new ArrayList<>(aabningstider);

        // Fjerner de tider, der allerede er booket på den dato
        for (Booking b : bookinger) {
            if (b.getDato().equals(dato)) {
                ledige.remove(b.getTid());
            }
        }

        return ledige;
    }
}
