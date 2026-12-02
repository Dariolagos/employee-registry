package se.iths.dario.employeeregister.model;

public class Anstalld {
    private int anstalldId;
    private String fornamn;
    private String efternamn;
    private Avdelning avdelning;   // Obligatorisk koppling (1:N)
    private Passerkort passerkort; // Valfri koppling, kan vara null (1:1)

    public Anstalld(int anstalldId, String fornamn, String efternamn, Avdelning avdelning) {
        if (avdelning == null) {
            throw new IllegalArgumentException("En anställd måste tillhöra en avdelning.");
        }
        this.anstalldId = anstalldId;
        this.fornamn = fornamn;
        this.efternamn = efternamn;
        this.avdelning = avdelning;
    }

    public void setPasserkort(Passerkort passerkort) {
        this.passerkort = passerkort;
    }

    public String getFullstandigtNamn() {
        return fornamn + " " + efternamn;
    }

    public Avdelning getAvdelning() {
        return avdelning;
    }

    public Passerkort getPasserkort() {
        return passerkort;
    }
}

