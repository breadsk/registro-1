package com.registro.registrojavafx;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class HelloController {

    @FXML
    private TextField campoNombre;

    @FXML
    private Label textoResultado;

    @FXML
    protected void procesarRegistro(){
        String nombre = campoNombre.getText();

        if(nombre.trim().isEmpty()){
            textoResultado.setStyle("-fx-text-fill: red; -fx-font-size: 16px;");
            textoResultado.setText("Error: Debes ingresar un nombre válido");
        }else{
            textoResultado.setStyle("-fx-text-fill: green; fx-font-size: 16px;");
            textoResultado.setText("!Registro exitoso! Bienvenido, " + nombre + ".");


            campoNombre.clear();
        }

    }

}
