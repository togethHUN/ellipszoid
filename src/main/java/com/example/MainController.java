/*
* File: MainController.java
* Author: Tóth Gergely
* Copyright: 2026, Tóth Gergely
* Group: Szoft I/N
* Date: 2026-04-24
* Github: https://github.com/togethHUN/
* Licenc: MIT
*/



package com.example;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;

public class MainController {

    @FXML
    private TextField AAxisField;

    @FXML
    private TextField BAxisField;

    @FXML
    private TextField CAxisField;

    @FXML TextField VolumeField;

    @FXML
    void onClickCalcButton(ActionEvent event) {
        this.startCalc();
    }





    void startCalc() {
        String aAxisStr = AAxisField.getText();
        double aAxis = Double.parseDouble(aAxisStr);

        String bAxisStr = BAxisField.getText();
        double bAxis = Double.parseDouble(bAxisStr);

        String cAxisStr = CAxisField.getText();
        double cAxis = Double.parseDouble(cAxisStr);

        if(Ellipsoid.calcVolume(aAxis, bAxis, cAxis) > 0.0) {
            double volume = Ellipsoid.calcVolume(aAxis, bAxis, cAxis);
            VolumeField.setText(String.valueOf(volume));
        }else{
            VolumeField.setText("Hibás adat!");
        }
        



    }

}
