// Importerar javad listtyper för dynamisk
import java.util.ArrayList;
import java.util.List;

// Ny class som samlar all logik
// List <biblioteksobjekt> är typen talar om för listan att den får hålla
// Objekt som bara får hålla objekt som är ett Biblioteksobjekt.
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
    // Metod som tar emot argument (int id) med for-each-loop och returnerar ett Biblioteksobjekt när den blir anropad.
    // eller null om inget hittas
    public Biblioteksobjekt hittaMedId(int id) {
        for (Biblioteksobjekt objekt : objektLista) {
            if (objekt.getId() == id) {
                return objekt;
            }
        }
        return null;
    }
    // Tar emot argument (string sokord) när metoden anropas
    // Int traffar = 0 skapar som håller koll på hur många objekt som matchar sökning.
    // Tolowercase gör att det inte blir skiftlägeskänsligt och inte returnerar false pga stor bokstav.
    // loopen går genom varje objekt, .contains() tittar i titel i varje objekt för att se om användarens sökord matchar
    public void sok (String sokord) {
        int traffar = 0;
        for (Biblioteksobjekt objekt : objektLista) {
            if (objekt.getTitel().toLowerCase().contains(sokord.toLowerCase())
                || objekt.getKategori().toLowerCase().contains(sokord.toLowerCase())) {
                objekt.visaInformation();
                traffar++;
            }
        }
        // om sökordet inte matchar och traffar förblir 0 körs blir utskrift inge träff.
            if (traffar == 0) {
            System.out.println("Ingen träff");
        }

    }
    // Hämtar först objektet med hjälp av hittaMedId
    // Om objektet finns (inte är null) tar vi bort det ur listan och returnerar true.
    // Finns inget objekt med det id:t skriver vi ett meddelande och returnerar false utan att krascha.
    public boolean taBort(int id) {
        Biblioteksobjekt objekt = hittaMedId(id);
        if (objekt != null) {
            objektLista.remove(objekt);
            System.out.println("Tog bort objekt med id " + id + ".");
            return true;
        }
        System.out.println("Inget objekt med id " + id + " hittades.");
        return false;
    }
    // Uppdaterar gemensamma fält (titel, utgivningsår, kategori) för objektet med angivet id.
    // Sker med hjälp av att man anropar medtoden hittaMedId(id) metoden fångar upp det man skickar man.
    // Returnerar true vid uppdatering, false om id saknas. Ogiltiga värden kastar IllegalArgumentException från setters.
    public boolean redigera(int id, String titel, int utgivningsar, String kategori) {
        Biblioteksobjekt objekt = hittaMedId(id);
        if (objekt == null) {
            System.out.println("Inget objekt med id " + id + " hittades.");
            return false;
        }

        objekt.setTitel(titel);
        objekt.setUtgivningsar(utgivningsar);
        objekt.setKategori(kategori);
        System.out.println("Uppdaterade objekt med id " + id + ".");
        return true;
    }
    public boolean laggTill(Biblioteksobjekt objekt) {
        if (objekt == null) {
            System.out.println("Ogiltigt objekt: kunde inte lägga till (null).");
            return false;
        }
        if (objekt.getId() <= 0 || hittaMedId(objekt.getId()) != null) {
            System.out.println("Ogiltigt eller redan upptaget id: " + objekt.getId() + ".");
            return false;
        }
        objektLista.add(objekt);
        System.out.println("Lade till objekt med id " + objekt.getId() + ".");
        return true;
    }

    // Genererar nästa lediga unika ID baserat på högsta befintliga ID i listan.
    public int genereraId() {
        int hogstaId = 0;
        for (Biblioteksobjekt objekt : objektLista) {
            if (objekt.getId() > hogstaId) {
                hogstaId = objekt.getId();
            }
        }
        return hogstaId + 1;
    }


}
