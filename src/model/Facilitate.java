package model;

public class Facilitate {
    private String nume;
    private String descriere;

    public Facilitate(String nume, String descriere) {
        this.nume = nume;
        this.descriere = descriere;
    }

    public String getNume() {
        return nume;
    }
    public String getDescriere() {
        return descriere;
    }
    @Override public String toString() {
        return nume + " - " + descriere;
    }
}
