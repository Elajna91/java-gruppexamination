
public class Inloggning {

    private Anvandare inloggadAnvandare;

    public boolean arInloggad() {
        return inloggadAnvandare != null;
    }

    public boolean loggaIn(Anvandare anvandare, String losenord) {

        if (anvandare != null && anvandare.kontrolleraLosenord(losenord)) {
            inloggadAnvandare = anvandare;
            return true;
        }

        return false;
    }

    public void loggaUt() {
        inloggadAnvandare = null;
    }

    public boolean arPersonal() {
        return arInloggad() &&
                inloggadAnvandare.getRoll().equals("PERSONAL");
    }

    public Anvandare getInloggadAnvandare() {
        return inloggadAnvandare;
    }
}
