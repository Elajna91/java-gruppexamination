public class Meny {


    //Instansvariabler
    private final BibliotekService bibliotek;
    private final AuthService auth;

    private boolean programKors = true;

    private static final String VERSION = "1.0.0";


    //Konstruktor
    public Meny(BibliotekService bibliotek, AuthService auth) {
        this.bibliotek = bibliotek;
        this.auth = auth;
    }

    //Programloop
    public void starta() {

        programKors = true;

        while (programKors) {

            try {

                visaHeader();

                if (auth.arInloggad()) {

                    visaPersonalMeny();

                    int val = Inmatning.lasHeltal("Ange ditt val: ");

                    hanteraPersonalVal(val);

                } else {

                    visaGastMeny();

                    int val = Inmatning.lasHeltal("Ange ditt val: ");

                    hanteraGastVal(val);
                }

            } catch (IllegalArgumentException e) {

                visaFelmeddelande(e.getMessage());
            }
        }
    }


    //Header
    private void visaHeader() {

        System.out.println();

        visaAvdelare();

        System.out.println(
                Farger.CYAN + Farger.FET +
                        "          LIBRARYVIEWR" +
                        Farger.RESET
        );

        System.out.println(
                Farger.GRA +
                        "    Library Management System" +
                        Farger.RESET
        );

        System.out.println(
                Farger.GRA +
                        "          Version " + VERSION +
                        Farger.RESET
        );

        visaAvdelare();

        if (auth.arInloggad()) {

            System.out.println(
                    "Användare: " +
                            Farger.GRON + "Personal" +
                            Farger.RESET
            );

        } else {

            System.out.println(
                    "Användare: " +
                            Farger.GUL + "Gäst" +
                            Farger.RESET
            );
        }

        visaAvdelare();
    }


    //Gästmeny
    private void visaGastMeny() {

        visaRubrik("GÄSTMENY");

        visaMenyalternativ(1, "Visa alla objekt");
        visaMenyalternativ(2, "Sök på ID");
        visaMenyalternativ(3, "Fritextsökning");
        visaMenyalternativ(4, "Logga in som personal");

        System.out.println();

        visaMenyalternativ(0, "Avsluta programmet");

        visaAvdelare();
    }


    //Personalmeny
    private void visaPersonalMeny() {

        visaRubrik("PERSONALMENY");

        visaMenyalternativ(1, "Visa alla objekt");
        visaMenyalternativ(2, "Sök på ID");
        visaMenyalternativ(3, "Fritextsökning");

        System.out.println();

        visaRubrik("ADMINISTRATION");

        visaMenyalternativ(4, "Lägg till objekt");
        visaMenyalternativ(5, "Redigera objekt");
        visaMenyalternativ(6, "Ta bort objekt");

        System.out.println();

        visaMenyalternativ(7, "Logga ut");
        visaMenyalternativ(0, "Avsluta programmet");

        visaAvdelare();
    }


    //Hantera gästens meny val
    private void hanteraGastVal(int val) {

        switch (val) {

            case 1 -> visaAllaObjekt();
            case 2 -> sokPaId();
            case 3 -> sokFritext();
            case 4 -> loggaIn();
            case 0 -> avsluta();

            default -> visaFelmeddelande(
                    "Ogiltigt menyval. Försök igen."
            );
        }
    }


    // Hantera personalens meny val
    private void hanteraPersonalVal(int val) {

        switch (val) {

            case 1 -> visaAllaObjekt();
            case 2 -> sokPaId();
            case 3 -> sokFritext();
            case 4 -> registreraObjekt();
            case 5 -> redigeraObjekt();
            case 6 -> taBortObjekt();
            case 7 -> loggaUt();
            case 0 -> avsluta();

            default -> visaFelmeddelande(
                    "Ogiltigt menyval. Försök igen."
            );
        }
    }


    //Visa alla biblioteksobjekt
    private void visaAllaObjekt() {

        visaRubrik("BIBLIOTEKSKATALOG");

        bibliotek.visaAlla();
    }


    //Sök på Id
    private void sokPaId() {

        visaRubrik("SÖK PÅ ID");

        int id = Inmatning.lasHeltal("Ange objektets ID: ");

        Biblioteksobjekt objekt = bibliotek.sokPaId(id);

        if (objekt == null) {

            visaFelmeddelande(
                    "Inget objekt hittades med ID " + id
            );

        } else {

            visaBekraftelse("Objekt hittades!");

            objekt.visaInformation();
        }
    }


    //Fritext sökning
    private void sokFritext() {

        visaRubrik("FRITEXTSÖKNING");

        System.out.println("Sök efter titel eller kategori.");

        String sokord = Inmatning.lasObligatoriskText(
                "Ange sökord: "
        );

        var resultat = bibliotek.sokFritext(sokord);

        if (resultat.isEmpty()) {

            visaFelmeddelande(
                    "Inga matchande objekt hittades."
            );

            return;
        }

        visaBekraftelse(
                resultat.size() + " objekt hittades."
        );

        for (Biblioteksobjekt objekt : resultat) {

            objekt.visaInformation();
        }
    }


    //Registrera nytt objekt
    private void registreraObjekt() {

        if (!kontrolleraBehorighet()) {
            return;
        }

        visaRubrik("REGISTRERA NYTT OBJEKT");

        visaMenyalternativ(1, "Bok");
        visaMenyalternativ(2, "Tidskrift");
        visaMenyalternativ(3, "Ljudbok");
        visaMenyalternativ(0, "Tillbaka");

        int typ = Inmatning.lasHeltal("Välj objekttyp: ");

        if (typ == 0) {
            return;
        }

        if (typ < 1 || typ > 3) {

            visaFelmeddelande("Ogiltig objekttyp.");

            return;
        }

        //Gemensamma egenskaper från Biblioteksobjekt
        String titel = Inmatning.lasObligatoriskText(
                "Ange titel: "
        );

        int utgivningsar = lasPositivtHeltal(
                "Ange utgivningsår: "
        );

        String kategori = Inmatning.lasObligatoriskText(
                "Ange kategori: "
        );

        int id = bibliotek.genereraId();

        Biblioteksobjekt objekt;

        //Skapar rätt typ av biblioteksobjekt
        switch (typ) {

            case 1 -> objekt = skapaBok(
                    id, titel, utgivningsar, kategori
            );

            case 2 -> objekt = skapaTidskrift(
                    id, titel, utgivningsar, kategori
            );

            case 3 -> objekt = skapaLjudbok(
                    id, titel, utgivningsar, kategori
            );

            default -> {
                return;
            }
        }

        //Lägger till objektet i bibliotekets lista
        if (bibliotek.laggTill(objekt)) {

            visaBekraftelse(
                    "Objektet har registrerats!"
            );

            System.out.println(
                    "Tilldelat ID: " + objekt.getId()
            );

        } else {

            visaFelmeddelande(
                    "Objektet kunde inte registreras."
            );
        }
    }


    //Skapa bok
    private Bok skapaBok(
            int id,
            String titel,
            int utgivningsar,
            String kategori
    ) {

        //Författare får lämnas tom enligt Bok.java
        String forfattare = Inmatning.lasText(
                "Ange författare (valfritt): "
        );

        int antalsidor = lasPositivtHeltal(
                "Ange antal sidor: "
        );

        return new Bok(
                id,
                titel,
                utgivningsar,
                kategori,
                forfattare,
                antalsidor
        );
    }


    //Skapa Tidskrift
    private Tidskrift skapaTidskrift(
            int id,
            String titel,
            int utgivningsar,
            String kategori
    ) {

        String utgivare = Inmatning.lasObligatoriskText(
                "Ange utgivare: "
        );

        int nummer = lasPositivtHeltal(
                "Ange tidskriftsnummer: "
        );

        String issn = Inmatning.lasObligatoriskText(
                "Ange ISSN: "
        );

        return new Tidskrift(
                id,
                titel,
                utgivningsar,
                kategori,
                utgivare,
                nummer,
                issn
        );
    }


    //Skapa Ljudbok
    private Ljudbok skapaLjudbok(
            int id,
            String titel,
            int utgivningsar,
            String kategori
    ) {

        String inlasare = Inmatning.lasObligatoriskText(
                "Ange inläsare: "
        );

        int speltid = lasPositivtHeltal(
                "Ange speltid i minuter: "
        );

        String sprak = Inmatning.lasObligatoriskText(
                "Ange språk: "
        );

        return new Ljudbok(
                id,
                titel,
                utgivningsar,
                kategori,
                inlasare,
                speltid,
                sprak
        );
    }


    //Redigera befintligt objekt
    private void redigeraObjekt() {

        if (!kontrolleraBehorighet()) {
            return;
        }

        visaRubrik("REDIGERA OBJEKT");

        int id = Inmatning.lasHeltal(
                "Ange ID på objektet: "
        );

        Biblioteksobjekt objekt = bibliotek.sokPaId(id);

        if (objekt == null) {

            visaFelmeddelande("Objektet finns inte.");

            return;
        }

        visaRubrik("NUVARANDE INFORMATION");

        objekt.visaInformation();

        visaRubrik("NY INFORMATION");

        String titel = Inmatning.lasObligatoriskText(
                "Ange ny titel: "
        );

        int utgivningsar = lasPositivtHeltal(
                "Ange nytt utgivningsår: "
        );

        String kategori = Inmatning.lasObligatoriskText(
                "Ange ny kategori: "
        );

        boolean uppdaterad = bibliotek.redigera(
                id,
                titel,
                utgivningsar,
                kategori
        );

        if (uppdaterad) {

            visaBekraftelse(
                    "Objektet har uppdaterats!"
            );

        } else {

            visaFelmeddelande(
                    "Objektet kunde inte uppdateras."
            );
        }
    }


    //Ta bort objekt
    private void taBortObjekt() {

        if (!kontrolleraBehorighet()) {
            return;
        }

        visaRubrik("TA BORT OBJEKT");

        int id = Inmatning.lasHeltal(
                "Ange ID på objektet: "
        );

        Biblioteksobjekt objekt = bibliotek.sokPaId(id);

        if (objekt == null) {

            visaFelmeddelande("Objektet finns inte.");

            return;
        }

        objekt.visaInformation();

        visaVarning("Objektet kommer att tas bort.");

        boolean bekraftat = Inmatning.lasJaNej(
                "Är du säker? (ja/nej): "
        );

        if (!bekraftat) {

            visaVarning("Borttagningen avbröts.");

            return;
        }

        if (bibliotek.taBort(id)) {

            visaBekraftelse(
                    "Objektet har tagits bort!"
            );

        } else {

            visaFelmeddelande(
                    "Objektet kunde inte tas bort."
            );
        }
    }


    //Inloggning
    private void loggaIn() {

        visaRubrik("PERSONALINLOGGNING");

        String losenord = Inmatning.lasText(
                "Ange lösenord: "
        );

        if (auth.loggaIn(losenord)) {

            visaBekraftelse(
                    "Du är nu inloggad som personal!"
            );

        } else {

            visaFelmeddelande(
                    "Felaktigt lösenord. Försök igen."
            );
        }
    }


    //Utloggning
    private void loggaUt() {

        auth.loggaUt();

        visaBekraftelse("Du har loggats ut.");
    }


    //Behörighetskontroll
    private boolean kontrolleraBehorighet() {

        if (!auth.arInloggad()) {

            visaFelmeddelande(
                    "Du måste vara inloggad som personal."
            );

            return false;
        }

        return true;
    }


    //Läs positivt heltal
    private int lasPositivtHeltal(String meddelande) {

        while (true) {

            int varde = Inmatning.lasHeltal(meddelande);

            if (varde > 0) {

                return varde;
            }

            visaFelmeddelande(
                    "Värdet måste vara större än 0."
            );
        }
    }


    //Visuella hjälpmetoder
    private void visaRubrik(String rubrik) {

        System.out.println();

        System.out.println(
                Farger.CYAN + Farger.FET +
                        rubrik +
                        Farger.RESET
        );

        visaAvdelare();
    }


    private void visaAvdelare() {

        System.out.println(
                Farger.GRA +
                        "========================================" +
                        Farger.RESET
        );
    }


    private void visaMenyalternativ(int nummer, String text) {

        System.out.printf(
                "%s[%02d]%s %s%n",
                Farger.CYAN,
                nummer,
                Farger.RESET,
                text
        );
    }


    private void visaBekraftelse(String meddelande) {

        System.out.println();

        System.out.println(
                Farger.GRON +
                        "[OK] " + meddelande +
                        Farger.RESET
        );
    }


    private void visaFelmeddelande(String meddelande) {

        System.out.println();

        System.out.println(
                Farger.ROD +
                        "[FEL] " + meddelande +
                        Farger.RESET
        );
    }


    private void visaVarning(String meddelande) {

        System.out.println();

        System.out.println(
                Farger.GUL +
                        "[OBS] " + meddelande +
                        Farger.RESET
        );
    }


    //Avsluta programmet
    private void avsluta() {

        programKors = false;

        visaAvdelare();

        System.out.println(
                Farger.CYAN +
                        "Tack för att du använder LibraryViewr!" +
                        Farger.RESET
        );

        visaAvdelare();
    }
}