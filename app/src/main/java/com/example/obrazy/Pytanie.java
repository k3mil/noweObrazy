package com.example.obrazy;
public class Pytanie {
    private int idObrazka;
    private String trescPytania;
    private boolean odpowiedzPoprawna;
    private String podpowiedz;
    private boolean czyUdzielonoPoprawnejOdpowiedzi;
public Pytanie(int idObrazka, String trescPytania, boolean odpowiedzPoprawna, String podpowiedz) {
    this.idObrazka = idObrazka;
    this.trescPytania = trescPytania;
    this.odpowiedzPoprawna = odpowiedzPoprawna;
    this.podpowiedz = podpowiedz;
    czyUdzielonoPoprawnejOdpowiedzi = false;
}

public int getIdObrazka() {
    return idObrazka;
}

public String getTrescPytania() {
    return trescPytania;
}

public boolean isOdpowiedzPoprawna() {
    return odpowiedzPoprawna;
}

public String getPodpowiedz() {
    return podpowiedz;
}

public boolean isCzyUdzielonoPoprawnejOdpowiedzi() {
    return czyUdzielonoPoprawnejOdpowiedzi;
}

public void setCzyUdzielonoPoprawnejOdpowiedzi(boolean czyUdzielonoPoprawnejOdpowiedzi) {
    this.czyUdzielonoPoprawnejOdpowiedzi = czyUdzielonoPoprawnejOdpowiedzi;
}}