public class Bok extends Biblioteksobjekt{
    private String forFattare;
    private int antalsidor;

    public Bok(int id, String titel, int utgivningsar, String kategori, String forfattare) {
        super(id, titel, utgivningsar, kategori);
        this.forFattare = forFattare;
    }

    public String getForfattare() {
        return forFattare;
    }

    public int getAntalsidor () {
        return antalsidor;
    }

    @Override
    public void visaInformation() {
        System.out.println();
    }

}

