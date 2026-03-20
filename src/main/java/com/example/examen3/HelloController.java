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
    private Rectangle rectangulo1;
    @FXML
    private Box cuadrado;
    @FXML
    private TextField campo1;
    @FXML
    private TextField campo2;
    @FXML
    private void onCirculo(){

        circulo.setVisible(false);
        circulo.setVisible(true);


    }
    @FXML
    private void onRectangulo(){

        rectangulo.setVisible(false);
        rectangulo.setVisible(true);

    }
    @FXML
    private void onCuadrado(){

        cuadrado.setVisible(false);
        cuadrado.setVisible(true);

    }



    @FXML
    private void FormulaCirculo(){
        double radio = Double.parseDouble(campo1.getText());
        double pi = 3.1416;
        resultado.setText("el resultado es" + (radio*radio * pi));


    }
    @FXML
    private void FormulaRectangulo(){
        double base = Double.parseDouble(campo1.getText());
        double altura = Double.parseDouble(campo2.getText());
        resultado.setText("el resultado es" + (base * altura));


    }
    @FXML
    private void FormulaCuadrado(){
        double lado = Double.parseDouble(campo1.getText());
        resultado.setText("el resultado es" + (lado * lado));


    }
}

