public class Customer {

    // Felter (variabler) til at gemme kundens oplysninger
    private String navn;             // Kundens navn
    private String telefonnummer;    // Kundens telefonnummer
    private String email;            // Kundens emailadresse

    // Constructor — bruges til at oprette en ny kunde
    public Customer(String navn, String telefonnummer, String email) {
        this.navn = navn;
        this.telefonnummer = telefonnummer;
        this.email = email;
    }

    // Getter-metoder — bruges til at hente værdierne fra objektet
    public String getNavn() {
        return navn;
    }

    public String getTelefonnummer() {
        return telefonnummer;
    }

    public String getEmail() {
        return email;
    }

    // toString-metoden — bestemmer hvordan objektet vises som tekst
    @Override
    public String toString() {
        // Når vi udskriver en Customer, vil det se sådan ud: "Navn (12345678)"
        return navn + " (" + telefonnummer + ")";
    }
}
