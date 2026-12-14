
public class Ljudbok extends Biblioteksobjekt {

    private String inlasare;
    private int speltid;
    private String sprak;


    public Ljudbok(
            int id,
            String titel,
            int utgivningsar,
            String kategori,
            String inlasare,
            int speltid,
            String sprak
    ) {
        super(id, titel, utgivningsar, kategori);

        setInlasare(inlasare);
        setSpeltid(speltid);
        setSprak(sprak);
    }


    public String getInlasare() {
        return inlasare;
    }

    public int getSpeltid() {
        return speltid;
    }

    public String getSprak() {
        return sprak;
    }


    public void setInlasare(String inlasare) {

        if (inlasare == null || inlasare.isBlank()) {
            throw new IllegalArgumentException(
                    "Inläsaren får inte vara tom."
            );
        }

        this.inlasare = inlasare.trim();
    }

    public void setSpeltid(int speltid) {

        if (speltid <= 0) {
            throw new IllegalArgumentException(
                    "Speltiden måste vara större än 0."
            );
        }

        this.speltid = speltid;
    }

    public void setSprak(String sprak) {

        if (sprak == null || sprak.isBlank()) {
            throw new IllegalArgumentException(
                    "Språket får inte vara tomt."
            );
        }

        this.sprak = sprak.trim();
    }


    @Override
    public void visaInformation() {

        System.out.println("========================================");
        System.out.println("               LJUD BOK");
        System.out.println("========================================");

        System.out.println("ID:           " + getId());
        System.out.println("Titel:        " + getTitel());
        System.out.println("Utgivningsår: " + getUtgivningsar());
        System.out.println("Kategori:     " + getKategori());
        System.out.println("Inläsare:     " + inlasare);
        System.out.println("Speltid:      " + speltid + " minuter");
        System.out.println("Språk:        " + sprak);

        System.out.println("========================================");
    }
}
