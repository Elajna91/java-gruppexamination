void main() {

    // Skapar programmets olika komponenter

    BibliotekService bibliotek = new BibliotekService();

    Inloggning inloggning = new Inloggning();

    Inmatning inmatning = new Inmatning();


    // Skapar användarkonton

    List<Anvandare> anvandare = List.of(

            new Anvandare(
                    "admin",
                    "admin123",
                    "PERSONAL"
            ),

            new Anvandare(
                    "user",
                    "user123",
                    "ANVANDARE"
            )
    );


    // Skapar menyn och skickar in komponenterna

    Meny meny = new Meny(
            bibliotek,
            inloggning,
            inmatning,
            anvandare
    );


    // Startar programmet

    meny.starta();
}
