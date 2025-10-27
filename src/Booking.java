public class Booking {

    // Felter (variabler), som gemmer information om bookingen
    private Customer kunde;   // Kunden, der har booket
    private String dato;      // Dato for bookingen (f.eks. "2025-10-21")
    private String tid;       // Tidspunkt for bookingen (f.eks. "10:00")
    private double beloeb;    // Beløb som kunden skal betale
    private boolean betalt;   // Om betalingen er gennemført eller ej

    // Constructor — bruges til at oprette en ny booking
    public Booking(Customer kunde, String dato, String tid) {
        this.kunde = kunde;
        this.dato = dato;
        this.tid = tid;
        this.beloeb = 0.0;    // Standardværdi — ingen betaling endnu
        this.betalt = false;  // Standardværdi — ikke betalt ved oprettelse
    }

    // Getter-metoder — bruges til at hente værdier fra objektet
    public Customer getKunde() {
        return kunde;
    }

    public String getDato() {
        return dato;
    }

    public String getTid() {
        return tid;
    }

    public double getBeloeb() {
        return beloeb;
    }

    public boolean isBetalt() {
        return betalt;
    }

    // Setter-metoder — bruges til at ændre værdier på en booking
    public void setBeloeb(double beloeb) {
        this.beloeb = beloeb;
    }

    public void setBetalt(boolean betalt) {
        this.betalt = betalt;
    }

    // toString-metoden — definerer hvordan booking-information vises som tekst
    @Override
    public String toString() {
        // Viser "Betalt" hvis true ellers "Ikke betalt"
        String status = betalt ? " Betalt" : " Ikke betalt";
        return kunde.getNavn() + " – " + dato + " kl. " + tid + " – " + beloeb + " kr. – " + status;
    }
}
