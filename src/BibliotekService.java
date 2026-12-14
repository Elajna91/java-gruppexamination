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
        objektLista.add(new Bok(1, "Lord of the rings", 1954, "Äventyr", "J.R.R Tolkien", 481));
    }
}