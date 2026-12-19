package model;

public class Locatie {
    private String judet;
    private String localitate;
    private String adresa;

    public Locatie(String judet, String localitate, String adresa) {
        this.judet = judet;
        this.localitate = localitate;
        this.adresa = adresa;
    }

    public String getJudet() {
        return judet;
    }
    public String getLocalitate() {
        return localitate;
    }
    public String getAdresa() {
        return adresa;
    }
    public void setAdresa(String adresa) {
        this.adresa = adresa;
    }

    @Override public String toString() {
        return localitate + ", jud. " + judet + ", " + adresa;
    }
}
