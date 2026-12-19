package model;

public class Proprietar {
    private int id;
    private String nume;
    private String telefon;
    private String email;

    public Proprietar(int id, String nume, String telefon, String email) {
        this.id = id;
        this.nume = nume;
        this.telefon = telefon;
        this.email = email;
    }

    public int getId() {
        return id;
    }
    public String getNume() {
        return nume;
    }
    public String getTelefon() {
        return telefon;
    }
    public String getEmail() {
        return email;
    }
    public void setTelefon(String telefon) {
        this.telefon = telefon;
    }
    @Override public String toString() {
        return id + " - " + nume + " (" + telefon + ")";
    }
}
