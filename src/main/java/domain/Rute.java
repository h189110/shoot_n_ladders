package domain;

public class Rute {

    private int nummer;

    public Rute() {
        this.nummer = 0; // eller 1 hvis du vil at brettet starter på 1
    }

    public Rute(int nummer) {
        this.nummer = nummer;
    }

    public int getNummer() {
        return nummer;
    }

    public void setNummer(int nummer) {
        this.nummer = nummer;
    }
}