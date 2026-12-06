/*
* File: NegyzetGula.java
* Author: Bauko Bojan
* Copyright: 2026, Bauko Bojan
* Group: Szoft II-E
* Date: 2026-12-06
* Github: https://github.com/baukobojan/bauko_bojan_negyzet_alapu_gula
* Licenc: MIT
*/

package com.example;

public class NegyzetGula {

    private double alapOldal;
    private double magassag;
    private double terfogat;

    public NegyzetGula() {
    }

    public NegyzetGula(double alapOldal, double magassag) {
        this.alapOldal = alapOldal;
        this.magassag = magassag;
        szamitTerfogat();
    }

    public double getAlapOldal() {
        return alapOldal;
    }

    public void setAlapOldal(double alapOldal) {
        this.alapOldal = alapOldal;
    }

    public double getMagassag() {
        return magassag;
    }

    public void setMagassag(double magassag) {
        this.magassag = magassag;
    }

    public double getTerfogat() {
        return terfogat;
    }

    public void szamitTerfogat() {
        this.terfogat = (Math.pow(this.alapOldal, 2) * this.magassag) / 3.0;
    }
}
