package com.example.examen3;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Rectangle;
import javafx.scene.shape.;
import javafx.scene.control.Label;



public class HelloController {
    @FXML
    private Label welcomeText;
    @FXML
    private Circle circulo;
    @FXML
    private Rectangle rectangulo;
    @FXML
    private  cuadrado;

    @FXML
    protected void onHelloButtonClick() {
        welcomeText.setText("Welcome to JavaFX Application!");
    }
}
