/*
* File: PrimaryController.java
* Author: Bauko Bojan
* Copyright: 2026, Bauko Bojan
* Group: Szoft II-E
* Date: 2026-12-06
* Github: https://github.com/baukobojan/bauko_bojan_negyzet_alapu_gula
* Licenc: MIT
*/

package com.example;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class PrimaryController {

    @FXML
    private TextField oldalMezo;

    @FXML
    private TextField magassagMezo;

    @FXML
    private Label eredmenyCimke;

    private double alapOldal;
    private double magassag;
    private NegyzetGula gula;

    @FXML
    private void onClickSzamitas() {
        String oldalSzoveg = oldalMezo.getText();
        String magassagSzoveg = magassagMezo.getText();

        if (szamEllenorzes(oldalSzoveg) && szamEllenorzes(magassagSzoveg)) {
            alapOldal = szammaAlakit(oldalSzoveg);
            magassag = szammaAlakit(magassagSzoveg);
            megoldasEsKiiras();
        } else {
            eredmenyCimke.setText("Hiba: csak pozitív valós számokat adj meg!");
        }
    }

    public boolean szamEllenorzes(String bemenet) {
        try {
            double ertek = Double.parseDouble(bemenet);
            return ertek > 0;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    public double szammaAlakit(String bemenet) {
        return Double.parseDouble(bemenet);
    }

    public void megoldasEsKiiras() {
        gula = new NegyzetGula(alapOldal, magassag);
        eredmenyCimke.setText("Térfogat: " + gula.getTerfogat());
    }
}
