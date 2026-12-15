// Importerar javad listtyper för dynamisk
import java.util.ArrayList;
import java.util.List;

// Ny class som samlar all logik
// List <biblioteksobjekt> är typen talar om för listan att den får hålla
// Objekt som bara får hålla objekt som ör ett Biblioteksobjekt.
// objektLista är variabelnamnet, new ArrayList skapar listan i minnet.
// objektLista lagrar listan.
public class BibliotekService {
    private final List<Biblioteksobjekt> objektLista = new ArrayList<>();

    //Konstruktor, körs varje gång ett nytt BibliotekService objekt skapas.
    public BibliotekService () {
        objektLista.add(new Bok(1, "The Fellowship of the ring", 2007, "Fantasy", "J.R.R Tolkien", 531));
        objektLista.add(new Bok(2, "Meditations", 2014, "Filosofi", "Marcus Aurelius", 181));
        objektLista.add(new Tidskrift(3, "Illustrerad Vetenskap", 2026, "Vetenskap", "Bonnier Publications", 12, "0109-2456"));
        objektLista.add(new Tidskrift(4, "National Geographic", 2026, "Natur", "National Geographic", 5, "0027-9358"));
        objektLista.add(new Ljudbok(5, "Hundraåringen som klev ut genom fönstret och försvann", 2009, "Komedi", "Björn Granath", 480, "Svenska"));
        objektLista.add(new Ljudbok(6, "En man som heter Ove", 2012, "Roman", "Johan Rheborg", 540, "Svenska"));

    }
    // For each loop, för varje Biblioteksobjekt (kallat objekt) i objektListan
    // Anropa objekt.visaInformation. (objekt nytt referens variabelnamn man hittar på)
    // Vid varje varv i loopen pekar objekt på nästa element i objektLista, objekt.visaInformation anropar metoden.
    public void visaAlla () {
        for (Biblioteksobjekt objekt : objektLista) {
            objekt.visaInformation();
        }
    }
    // Metod som tar emot argument (int id) med for-each-loop och returnerar ett Biblioteksobjekt
    // eller null om inget hittas
    public Biblioteksobjekt hittaMedId(int id) {
        for (Biblioteksobjekt objekt : objektLista) {
            if (objekt.getId() == id) {
                return objekt;
            }
        }
        return null;
    }
}