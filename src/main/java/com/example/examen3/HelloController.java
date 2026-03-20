package com.example.examen3;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Rectangle;
import javafx.scene.shape.Box;



public class HelloController {
    @FXML
    private Label resultado;
    @FXML
    private Circle circulo;
    @FXML
    private Rectangle rectangulo;
    @FXML
    private Box cuadrado;
    @FXML
    private TextField campo1;
    @FXML
    private TextField campo2;
    @FXML
    private void onCirculo(){
        circulo.setVisible(false);
    }
    @FXML
    private void onRectangulo(){
        rectangulo.setVisible(false);
    }
    @FXML
    private void onCuadrado(){
        cuadrado.setVisible(false);
    }



    @FXML
    protected void Circulo1(){
        double radio = Double.parseDouble(campo1.getText());
        double pi = 3.1416;
        resultado = ("El resultado es" + ());

    }
}
