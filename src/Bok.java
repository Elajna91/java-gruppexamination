public class Bok extends Biblioteksobjekt{
    //Variabler
    private String forfattare;
    private int antalsidor;
    // Konstruktor
    public Bok(int id, String titel, int utgivningsar, String kategori, String forfattare, int antalsidor) {
        super(id, titel, utgivningsar, kategori);
        // Bokens egna egenskaper
        setForfattare(forfattare);
        setAntalsidor(antalsidor);
    }

    // Setter med kontroll, om forfattare saknar värde (null), tomt eller fyllt med mellanslag körs "Okänd författare"
    // Annars lägg nytt värde och ta bort blanksteg.
    public void setForfattare(String forfattare) {
        if (forfattare == null || forfattare.isBlank()) {
            this.forfattare = "Okänd författare";
        } else {
            this.forfattare = forfattare.strip();
        }
    }

    // Setter som tar emot argument antalsidor och kör villkor:
    // Om antalsidor är > 0 så sätt nya värdet värde, annars skicka felmeddelande.
    public void setAntalsidor(int antalsidor) {

        if (antalsidor <= 0) {
            throw new IllegalArgumentException(
                    "Antalet sidor måste vara större än 0."
            );
        }

        this.antalsidor = antalsidor;
    }

    // Getters
    public String getForfattare() {
        return forfattare;
    }

    public int getAntalsidor () {
        return antalsidor;
    }

    @Override
    public void visaInformation() {

        System.out.println("========================================");
        System.out.println("                  BOK");
        System.out.println("========================================");

        System.out.println("ID:           " + getId());
        System.out.println("Titel:        " + getTitel());
        System.out.println("Utgivningsår: " + getUtgivningsar());
        System.out.println("Kategori:     " + getKategori());
        System.out.println("Författare:   " + forfattare);
        System.out.println("Antal sidor:  " + antalsidor);

        System.out.println("========================================");
    }

}

