/*
* File: App.java
* Author: Bauko Bojan
* Copyright: 2026, Bauko Bojan
* Group: Szoft II-E
* Date: 2026-12-06
* Github: https://github.com/baukobojan/bauko_bojan_negyzet_alapu_gula
* Licenc: MIT
*/

package com.example;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class App extends Application {

    private static Scene scene;

    @Override
    public void start(Stage stage) throws IOException {
        scene = new Scene(loadFXML("primary"), 320, 260);
        stage.setTitle("Négyzet alapú gúla - Bauko Bojan");
        stage.setScene(scene);
        stage.show();
    }

    private static Parent loadFXML(String fxml) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource(fxml + ".fxml"));
        return fxmlLoader.load();
    }

    public static void main(String[] args) {
        launch();
    }
}
