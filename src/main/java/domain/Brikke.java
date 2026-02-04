package domain;

public class Brikke {

    private int posisjon;

    public Brikke() {
        this.posisjon = 1; // startposisjon
    }

    public int getPosisjon() {
        return posisjon;
    }

    public void setPosisjon(int posisjon) {
        this.posisjon = posisjon;
    }

    // valgfritt: flytt metoder
    public void flytt(int antallRuter) {
        this.posisjon += antallRuter;
    }
}