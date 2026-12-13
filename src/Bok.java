public class Bok extends Biblioteksobjekt{
    private String forfattare;
    private int antalsidor;

    public Bok(int id, String titel, int utgivningsar, String kategori, String forfattare) {
        super(id, titel, utgivningsar, kategori);
        this.forfattare = forfattare;
    }

    @Override
    public void visaInformmation() {
        System.out.println();
    }
}

