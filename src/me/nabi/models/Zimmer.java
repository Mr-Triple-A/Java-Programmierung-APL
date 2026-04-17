package me.nabi.models;

public class Zimmer {
    private final int zimmerNummer;
    private final Integer zimmerTyp;
    private boolean available;

    public Zimmer(int zimmerNummer, Integer zimmerTyp) {
        this.zimmerNummer = zimmerNummer;
        this.zimmerTyp = zimmerTyp;
        this.available = true; // Zimmer sind standardmäßig verfügbar
    }

    public int getZimmerNummer() {
        return zimmerNummer;
    }

    public Integer getZimmerTyp() {
        return zimmerTyp;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    @Override
    public String toString() {
        return "Zimmer [Zimmernummer=" + zimmerNummer + ", ZimmerTyp=" + zimmerTyp + "]";
    }
}
