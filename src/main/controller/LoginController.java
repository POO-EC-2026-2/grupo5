package com.folium.controller;

import com.folium.model.Perfil;
import com.folium.model.Usuario;
import com.folium.util.Dados;
import com.folium.util.Sessao;
import com.folium.util.Telas;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

import java.util.Optional;

public class LoginController {

    @FXML
    private TextField campoLogin;
    @FXML
    private PasswordField campoSenha;
    @FXML
    private Label labelErro;
    @FXML
    private void irParaSenha() {
        campoSenha.requestFocus();
    }

    @FXML
    private void entrar() {
        Optional<Usuario> usuario = Dados.getUsuarios().autenticar(campoLogin.getText(), campoSenha.getText());

        if (usuario.isEmpty()) {
            labelErro.setText("Login ou senha incorretos.");
            campoSenha.clear();
            campoSenha.requestFocus();
            return;
        }

        Sessao.iniciar(usuario.get());

        // cada perfil vai para o próprio menu
        if (usuario.get().getPerfil() == Perfil.COLETOR) {
            Telas.abrir(campoLogin, "MenuColetor.fxml");
        } else {
            Telas.abrir(campoLogin, "MenuAnalista.fxml");
        }
    }
}
