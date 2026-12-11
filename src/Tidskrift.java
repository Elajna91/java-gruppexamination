public class Tidskrift extends Biblioteksobjekt {

    //Instansvariabler
    private String utgivare;
    private int nummer;
    private String issn;

    //Konstanter
    public Tidskrift(
            int id,
            String titel,
            int utgivningsar,
            String kategori,
            String utgivare,
            int nummmer,
            String issn
    ) {
        // Gemensammma egenskaper från superklassen
        super(id, titel, utgivningsar, kategori);

        //Tidskriftens egna egenskaper
        setUtgivare(utgivare);
        setNummmer(nummmer);
        setIssn(issn);
    }

    //Getters
    public String getUtgivare() {
        return utgivare;
    }

    public int getNummer() {
        return nummer;
    }

    public String getIssn() {
        return issn;
    }

    //Setters och validering
    public void setUtgivare(String utgivare) {

        if (utgivare == null || utgivare.isBlank()) {
            throw new IllegalArgumentException(
                    "Utgivaren får inte vara tom."
            );
        }

        this.utgivare = utgivare.trim();
    }

    public void setNummer(int nummer) {

        if (nummer <= 0) {
            throw new IllegalArgumentException(
                    "Numret mmåste vara större än 0."
            );
        }

        this.nummer = nummer;
    }

    public void setIssn(String issn) {

        if (issn == null || issn.isBlank()) {
            throw new IllegalArgumentException(
                    "ISSN får inte vara tomt."
            );
        }

        this.issn = issn.trim();
    }

    //Overide - Visa informmation
    @Override
    public void visaInformation() {

        System.out.println("========================================");
        System.out.println("               TIDSKRIFT");
        System.out.println("========================================");

        System.out.println("ID:           " + getId());
        System.out.println("Titel:        " + getTitel());
        System.out.println("Utgivningsår: " + getUtgivningsar());
        System.out.println("Kategori:     " + getKategori());
        System.out.println("Utgivare:     " + utgivare);
        System.out.println("Nummer:       " + nummer);
        System.out.println("ISSN:         " + issn);

        System.out.println("========================================");
    }
}
