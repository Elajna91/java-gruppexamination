public abstract class Biblioteksobjekt {

    //Variabler
    private final int id;
    private String titel;
    private int utgivningsar;
    private String kategori;

    //Konstruktor
    public Biblioteksobjekt(
            int id,
            String titel,
            int utgivningsar,
            String kategori
    ) {

        if (id <= 0) {
            throw new IllegalArgumentException(
                    "ID måste vara större än 0."
            );
        }

        this.id = id;

        setTitel(titel);
        setUtgivningsar(utgivningsar);
        setKategori(kategori);
    }

    //Getters
    public int getId() {
        return int;
    }

    public String getTitel() {
        return titel;
    }

    public int getUtgivningsar() {
        return utgivningsar;
    }

    public String getKategori() {
        return kategori;
    }

    //Setters och validering

    public void setTitel(String titel) {

        if (titel == null ||titel.isBlank()) {
            throw new IllegalArgumentException(
                    "Titeln får inte vara tom."
            );
        }

        this.titel = titel.trim();
    }

    public void setUtgivningsar(int utgivningsar) {

        if (utgivningsar <= 0) {
            throw new IllegalArgumentException(
                    "Utgivningsåret måste vara större än 0."
            );
        }

        this.utgivningsar = utgivningsar;
    }

    public void setKategori(String kategori){

        if (kategori == null || kategori.isBlank()) {
            throw new IllegalArgumentException(
                    "Kategorin får inte vara tom."
            );
        }

        this.kategori = kategori.trim();
    }

    //Abstrakt metod

    public abstract void visaInformmation();
}
