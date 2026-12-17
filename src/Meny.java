import java.util.List;
import java.util.NoSuchElementException;

public class Meny {

    // ========================================
    // INSTANSVARIABLER
    // ========================================

    private final BibliotekService bibliotek;
    private final Inloggning inloggning;
    private final Inmatning inmatning;
    private final List<Anvandare> anvandare;

    private boolean programKors = true;

    private static final String VERSION = "1.0.0";


    // ========================================
    // KONSTRUKTOR
    // ========================================

    public Meny(
            BibliotekService bibliotek,
            Inloggning inloggning,
            Inmatning inmatning,
            List<Anvandare> anvandare
    ) {
        this.bibliotek = bibliotek;
        this.inloggning = inloggning;
        this.inmatning = inmatning;
        this.anvandare = anvandare;
    }


    // ========================================
    // PROGRAMLOOP
    // ========================================

    public void starta() {

        programKors = true;

        while (programKors) {

            try {

                visaHeader();

                if (inloggning.arPersonal()) {

                    visaPersonalMeny();

                    int val = inmatning.lasHeltal(
                            "Ange ditt val: "
                    );

                    hanteraPersonalVal(val);

                } else {

                    visaGastMeny();

                    int val = inmatning.lasHeltal(
                            "Ange ditt val: "
                    );

                    hanteraGastVal(val);
                }

            } catch (IllegalArgumentException e) {

                visaFelmeddelande(e.getMessage());

            } catch (NoSuchElementException e) {

                avsluta();
            }
        }
    }


    // ========================================
    // HEADER
    // ========================================

    private void visaHeader() {

        System.out.println();

        visaAvdelare();

        System.out.println(
                Farger.CYAN + Farger.FET +
                        "              BIBLIOTEKET" +
                        Farger.RESET
        );

        System.out.println(
                Farger.GRA +
                        "             Version " + VERSION +
                        Farger.RESET
        );

        visaAvdelare();

        // Visar aktuell användare och roll

        if (inloggning.arInloggad()) {

            Anvandare aktuell =
                    inloggning.getInloggadAnvandare();

            System.out.println(
                    "Användare: " +
                            Farger.CYAN +
                            aktuell.getAnvandarnamn() +
                            Farger.RESET
            );

            if (inloggning.arPersonal()) {

                System.out.println(
                        "Roll: " +
                                Farger.GRON + "Personal" +
                                Farger.RESET
                );

            } else {

                System.out.println(
                        "Roll: " +
                                Farger.GUL + "Användare" +
                                Farger.RESET
                );
            }

        } else {

            System.out.println(
                    "Användare: " +
                            Farger.GUL + "Gäst" +
                            Farger.RESET
            );
        }

        visaAvdelare();
    }


    // ========================================
    // GÄSTMENY / ANVÄNDARMENY
    // ========================================

    private void visaGastMeny() {

        if (inloggning.arInloggad()) {

            visaRubrik("ANVÄNDARMENY");

        } else {

            visaRubrik("GÄSTMENY");
        }

        visaMenyalternativ(1, "Visa alla objekt");
        visaMenyalternativ(2, "Sök på ID");
        visaMenyalternativ(3, "Fritextsökning");

        if (inloggning.arInloggad()) {

            visaMenyalternativ(4, "Logga ut");

        } else {

            visaMenyalternativ(4, "Logga in");
        }

        System.out.println();

        visaMenyalternativ(0, "Avsluta programmet");

        visaAvdelare();
    }


    // ========================================
    // PERSONALMENY
    // ========================================

    private void visaPersonalMeny() {

        visaRubrik("PERSONALMENY");

        visaMenyalternativ(1, "Visa alla objekt");
        visaMenyalternativ(2, "Sök på ID");
        visaMenyalternativ(3, "Fritextsökning");

        visaRubrik("ADMINISTRATION");

        visaMenyalternativ(4, "Lägg till objekt");
        visaMenyalternativ(5, "Redigera objekt");
        visaMenyalternativ(6, "Ta bort objekt");

        System.out.println();

        visaMenyalternativ(7, "Logga ut");
        visaMenyalternativ(0, "Avsluta programmet");

        visaAvdelare();
    }


    // ========================================
    // HANTERA GÄSTENS MENYVAL
    // ========================================

    private void hanteraGastVal(int val) {

        switch (val) {

            case 1 -> visaAllaObjekt();

            case 2 -> sokPaId();

            case 3 -> sokFritext();

            case 4 -> {

                if (inloggning.arInloggad()) {

                    loggaUt();

                } else {

                    loggaIn();
                }
            }

            case 0 -> avsluta();

            default -> visaFelmeddelande(
                    "Ogiltigt menyval. Försök igen."
            );
        }
    }


    // ========================================
    // HANTERA PERSONALENS MENYVAL
    // ========================================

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


    // ========================================
    // VISA ALLA BIBLIOTEKSOBJEKT
    // ========================================

    private void visaAllaObjekt() {

        visaRubrik("BIBLIOTEKSKATALOG");

        bibliotek.visaAlla();
    }


    // ========================================
    // SÖK PÅ ID
    // ========================================

    private void sokPaId() {

        visaRubrik("SÖK PÅ ID");

        int id = inmatning.lasHeltal(
                "Ange objektets ID: "
        );

        Biblioteksobjekt objekt =
                bibliotek.hittaMedId(id);

        if (objekt == null) {

            visaFelmeddelande(
                    "Inget objekt hittades med ID " + id
            );

            return;
        }

        visaBekraftelse("Objekt hittades!");

        objekt.visaInformation();
    }


    // ========================================
    // FRITEXTSÖKNING
    // ========================================

    private void sokFritext() {

        visaRubrik("FRITEXTSÖKNING");

        System.out.println(
                "Sök efter titel eller kategori."
        );

        String sokord = lasObligatoriskText(
                "Ange sökord: "
        );

        // BibliotekService visar själv alla träffar

        bibliotek.sok(sokord);
    }


    // ========================================
    // REGISTRERA NYTT OBJEKT
    // ========================================

    private void registreraObjekt() {
        if (!kontrolleraBehorighet()) {
            return;
        }

        visaRubrik("REGISTRERA NYTT OBJEKT");

        // Välj vilken typ av objekt som ska skapas
        visaMenyalternativ(1, "Bok");
        visaMenyalternativ(2, "Tidskrift");
        visaMenyalternativ(3, "Ljudbok");
        visaMenyalternativ(0, "Tillbaka");

        int val = inmatning.lasHeltal("Ange ditt val: ");

        if (val == 0) {
            return;
        }

        if (val < 1 || val > 3) {
            visaFelmeddelande("Ogiltigt val.");
            return;
        }

        // Gemensamma egenskaper för alla objekt
        int id = lasPositivtHeltal("Ange ID: ");

        // Kontrollera att ID inte redan används
        if (bibliotek.hittaMedId(id) != null) {
            visaFelmeddelande("Detta ID används redan.");
            return;
        }

        String titel = lasObligatoriskText("Ange titel: ");

        int utgivningsar = lasPositivtHeltal(
                "Ange utgivningsår: "
        );

        String kategori = lasObligatoriskText(
                "Ange kategori: "
        );

        // Referens till det nya objektet
        Biblioteksobjekt nyttObjekt;

        // Skapar rätt typ av objekt beroende på menyval
        switch (val) {

            case 1 -> {
                String forfattare = lasObligatoriskText(
                        "Ange författare: "
                );

                int antalSidor = lasPositivtHeltal(
                        "Ange antal sidor: "
                );

                nyttObjekt = new Bok(
                        id,
                        titel,
                        utgivningsar,
                        kategori,
                        forfattare,
                        antalSidor
                );
            }

            case 2 -> {
                String utgivare = lasObligatoriskText(
                        "Ange utgivare: "
                );

                int nummer = lasPositivtHeltal(
                        "Ange nummer: "
                );

                String issn = lasObligatoriskText(
                        "Ange ISSN: "
                );

                nyttObjekt = new Tidskrift(
                        id,
                        titel,
                        utgivningsar,
                        kategori,
                        utgivare,
                        nummer,
                        issn
                );
            }

            case 3 -> {
                String upplasare = lasObligatoriskText(
                        "Ange uppläsare: "
                );

                int speltid = lasPositivtHeltal(
                        "Ange speltid i minuter: "
                );

                String sprak = lasObligatoriskText(
                        "Ange språk: "
                );

                nyttObjekt = new Ljudbok(
                        id,
                        titel,
                        utgivningsar,
                        kategori,
                        upplasare,
                        speltid,
                        sprak
                );
            }

            default -> {
                visaFelmeddelande("Ogiltigt val.");
                return;
            }
        }

        // Lägger till det nya objektet i bibliotekets lista
        bibliotek.laggTill(nyttObjekt);
    }


    // ========================================
    // REDIGERA BEFINTLIGT OBJEKT
    // ========================================

    private void redigeraObjekt() {

        if (!kontrolleraBehorighet()) {
            return;
        }

        visaRubrik("REDIGERA OBJEKT");

        int id = inmatning.lasHeltal(
                "Ange ID på objektet: "
        );

        Biblioteksobjekt objekt =
                bibliotek.hittaMedId(id);

        if (objekt == null) {

            visaFelmeddelande("Objektet finns inte.");

            return;
        }

        visaRubrik("NUVARANDE INFORMATION");

        objekt.visaInformation();

        visaRubrik("NY INFORMATION");

        String titel = lasObligatoriskText(
                "Ange ny titel: "
        );

        int utgivningsar = lasPositivtHeltal(
                "Ange nytt utgivningsår: "
        );

        String kategori = lasObligatoriskText(
                "Ange ny kategori: "
        );

        // Uppdaterar objektets gemensamma egenskaper

        bibliotek.redigera(
                id,
                titel,
                utgivningsar,
                kategori
        );
    }


    // ========================================
    // TA BORT OBJEKT
    // ========================================

    private void taBortObjekt() {

        if (!kontrolleraBehorighet()) {
            return;
        }

        visaRubrik("TA BORT OBJEKT");

        int id = inmatning.lasHeltal(
                "Ange ID på objektet: "
        );

        Biblioteksobjekt objekt =
                bibliotek.hittaMedId(id);

        if (objekt == null) {

            visaFelmeddelande("Objektet finns inte.");

            return;
        }

        objekt.visaInformation();

        visaVarning(
                "Objektet kommer att tas bort."
        );

        if (!lasJaNej("Är du säker? (ja/nej): ")) {

            visaVarning("Borttagningen avbröts.");

            return;
        }

        bibliotek.taBort(id);
    }


    // ========================================
    // INLOGGNING
    // ========================================

    private void loggaIn() {

        visaRubrik("INLOGGNING");

        String anvandarnamn = lasObligatoriskText(
                "Ange användarnamn: "
        );

        String losenord = inmatning.lasText(
                "Ange lösenord: "
        );

        Anvandare hittadAnvandare = null;

        // Söker efter användaren i listan

        for (Anvandare person : anvandare) {

            if (person.getAnvandarnamn()
                    .equals(anvandarnamn)) {

                hittadAnvandare = person;

                break;
            }
        }

        // Kontrollerar användarens lösenord

        if (inloggning.loggaIn(
                hittadAnvandare, losenord
        )) {

            visaBekraftelse(
                    "Välkommen, " +
                            hittadAnvandare.getAnvandarnamn() +
                            "!"
            );

        } else {

            visaFelmeddelande(
                    "Felaktigt användarnamn eller lösenord."
            );
        }
    }


    // ========================================
    // UTLOGGNING
    // ========================================

    private void loggaUt() {

        inloggning.loggaUt();

        visaBekraftelse("Du har loggats ut.");
    }


    // ========================================
    // BEHÖRIGHETSKONTROLL
    // ========================================

    private boolean kontrolleraBehorighet() {

        if (!inloggning.arPersonal()) {

            visaFelmeddelande(
                    "Du måste vara inloggad som personal."
            );

            return false;
        }

        return true;
    }


    // ========================================
    // HJÄLPMETODER FÖR INMATNING
    // ========================================

    private int lasPositivtHeltal(String meddelande) {

        while (true) {

            int varde = inmatning.lasHeltal(
                    meddelande
            );

            if (varde > 0) {

                return varde;
            }

            visaFelmeddelande(
                    "Värdet måste vara större än 0."
            );
        }
    }


    private String lasObligatoriskText(
            String meddelande
    ) {

        while (true) {

            String text = inmatning.lasText(
                    meddelande
            );

            if (!text.isBlank()) {

                return text.trim();
            }

            visaFelmeddelande(
                    "Värdet får inte vara tomt."
            );
        }
    }


    private boolean lasJaNej(String meddelande) {

        while (true) {

            String svar = inmatning.lasText(
                    meddelande
            ).trim();

            if (svar.equalsIgnoreCase("ja")) {

                return true;
            }

            if (svar.equalsIgnoreCase("nej")) {

                return false;
            }

            visaFelmeddelande(
                    "Du måste svara ja eller nej."
            );
        }
    }


    // ========================================
    // VISUELLA HJÄLPMETODER
    // ========================================

    private void visaRubrik(String rubrik) {

        System.out.println();

        System.out.println(
                Farger.CYAN +
                        Farger.FET +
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


    private void visaMenyalternativ(
            int nummer,
            String text
    ) {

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


    // ========================================
    // AVSLUTA PROGRAMMET
    // ========================================

    private void avsluta() {

        programKors = false;

        inloggning.loggaUt();

        visaAvdelare();

        System.out.println(
                Farger.CYAN +
                        "Tack för ditt besök på biblioteket!" +
                        Farger.RESET
        );

        visaAvdelare();
    }
}