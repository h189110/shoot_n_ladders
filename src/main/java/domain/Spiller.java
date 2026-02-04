package domain;

public class Spiller {
    private String navn;
    private Brikke brikke;

    public Spiller(String navn) {
        this.navn = navn;
        this.brikke = new Brikke();
    }

    public String getNavn() {
        return navn;
    }

    public Brikke getBrikke() {
        return brikke;
    }
}
