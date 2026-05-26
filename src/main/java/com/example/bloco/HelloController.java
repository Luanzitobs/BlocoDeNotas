package com.example.bloco;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import javafx.scene.Node;
import javafx.event.ActionEvent;
import java.io.IOException;

public class HelloController {

    @FXML
    private TextField campoNome;

    @FXML
    private Label textoBoasVindas;

    @FXML
    protected void aoClicarNoBotao(ActionEvent event) {
        String nome = campoNome.getText();

        if (nome.isEmpty()) {
            textoBoasVindas.setText("Por favor, digite um nome!");
            return;
        }

        try {
            // 1. Carrega o FXML da nova tela do bloco
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/bloco/bloco-view.fxml"));
            Scene novaCena = new Scene(loader.load());

            // 2. Pega o controlador da nova tela para passar o nome do usuário
            BlocoController blocoController = loader.getController();
            blocoController.definirNomeUsuario(nome);

            // 3. Pega a janela atual (Stage) e muda a cena para a tela do bloco
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(novaCena);
            stage.setTitle("Bloco de Notas");
            stage.show();

        } catch (IOException e) {
            e.printStackTrace();
            textoBoasVindas.setText("Erro ao abrir o bloco de notas.");
        }
    }
}