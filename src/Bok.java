public class Bok extends Biblioteksobjekt{
    private String forfattare;
    private int antalsidor;
    // Konstruktor
    public Bok(int id, String titel, int utgivningsar, String kategori, String forfattare) {
        super(id, titel, utgivningsar, kategori);
        setForfattare(forfattare);
    }
    // Setter med kontroll, om forfattare är tom eller fyllt med mellanslag körs ""
    // Annars körs ta bort blanksteg runt text och spara rensade sträng i this.fortfattare.
    public void setForfattare(String forfattare) {
        if (forfattare == null || forfattare.isBlank()) {
            this.forfattare = "Okänd författare";
        } else {
            this.forfattare = forfattare.strip();
        }
    }

    // Getters
    public String getForfattare() {
        return forfattare;
    }

    public int getAntalsidor () {
        return antalsidor;
    }


    @Override
    public void visaInformation () {
        System.out.println("Bok: " + getTitel() + " | " + getUtgivningsar() + " | " + forfattare + " | " + antalsidor + " Sidor");
        System.out.println("ID: " + getId() + "| Kategori: " + getKategori());
    }

}

