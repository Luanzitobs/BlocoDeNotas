package com.example.bloco;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;

public class BlocoController {

    @FXML
    private Label labelUsuario;

    @FXML
    private TextArea areaTexto;

    // Método para receber o nome vindo da primeira tela
    public void definirNomeUsuario(String nome) {
        labelUsuario.setText("Bloco de Notas de: " + nome);
    }

    @FXML
    protected void aoClicarEmSalvar() {
        String texto = areaTexto.getText();
        // Por enquanto, vamos apenas simular o salvamento no console
        System.out.println("Texto salvo com sucesso:\n" + texto);
    }
}