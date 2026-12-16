
public class Anvandare {

    private final String anvandarnamn;
    private final String losenord;
    private final String roll;

    public Anvandare(String anvandarnamn, String losenord, String roll) {

        if (anvandarnamn == null || anvandarnamn.isBlank()) {
            throw new IllegalArgumentException("Användarnamn får inte vara tomt.");
        }

        if (losenord == null || losenord.isBlank()) {
            throw new IllegalArgumentException("Lösenord får inte vara tomt.");
        }

        if (roll == null || (!roll.equals("PERSONAL") && !roll.equals("ANVANDARE"))) {
            throw new IllegalArgumentException("Ogiltig användarroll.");
        }

        this.anvandarnamn = anvandarnamn;
        this.losenord = losenord;
        this.roll = roll;
    }

    public String getAnvandarnamn() {
        return anvandarnamn;
    }

    public String getRoll() {
        return roll;
    }

    public boolean kontrolleraLosenord(String losenord) {
        return this.losenord.equals(losenord);
    }
}
