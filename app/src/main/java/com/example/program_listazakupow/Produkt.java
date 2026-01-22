package com.example.program_listazakupow;

public class Produkt {
    private String nazwa;
    private double cena;
    private String kategoria;

    /**
     * Konstruktor produktu.
     * @param nazwa Nazwa produktu.
     * @param cena Cena produktu.
     * @param kategoria Kategoria produktu.
     */
    public Produkt(String nazwa, double cena, String kategoria) {
        this.nazwa = nazwa;
        this.cena = cena;
        this.kategoria = kategoria;
    }

    /**
     * Zwraca nazwę produktu.
     * @return Nazwa.
     */
    public String getNazwa() {
        return nazwa;
    }

    /**
     * Zwraca cenę produktu.
     * @return Cena.
     */
    public double getCena() {
        return cena;
    }

    /**
     * Zwraca kategorię produktu.
     * @return Kategoria.
     */
    public String getKategoria() {
        return kategoria;
    }

    @Override
    public String toString() {
        return nazwa + ", " + cena + "zł, " + kategoria;
    }
}
