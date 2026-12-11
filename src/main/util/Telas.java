package com.folium.util;

import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.TextInputDialog;

import java.util.Optional;

public class Telas {

    public static <T> T abrir(Node origem, String nomeDoFxml) {
        try {
            FXMLLoader loader = new FXMLLoader(Telas.class.getResource("/com/folium/view/" + nomeDoFxml));
            Parent raiz = loader.load();
            origem.getScene().setRoot(raiz);
            return loader.getController();
        } catch (Exception e) {
            e.printStackTrace();
            erro("Não foi possível abrir a tela " + nomeDoFxml + ".\n" + e.getMessage());
            return null;
        }
    }

    public static void voltarAoMenu(Node origem) {
        if (Sessao.ehColetor()) {
            abrir(origem, "MenuColetor.fxml");
        } else {
            abrir(origem, "MenuAnalista.fxml");
        }
    }

    public static void sair(Node origem) {
        Sessao.encerrar();
        abrir(origem, "Login.fxml");
    }

    public static void info(String mensagem) {
        mostrar(Alert.AlertType.INFORMATION, mensagem);
    }

    public static void aviso(String mensagem) {
        mostrar(Alert.AlertType.WARNING, mensagem);
    }

    public static void erro(String mensagem) {
        mostrar(Alert.AlertType.ERROR, mensagem);
    }

    private static void mostrar(Alert.AlertType tipo, String mensagem) {
        Alert alerta = new Alert(tipo);
        alerta.setTitle("FOLIUM");
        alerta.setHeaderText(null);
        alerta.setContentText(mensagem);
        alerta.showAndWait();
    }

    public static boolean confirmar(String mensagem) {
        Alert alerta = new Alert(Alert.AlertType.CONFIRMATION, mensagem, ButtonType.YES, ButtonType.NO);
        alerta.setTitle("FOLIUM");
        alerta.setHeaderText(null);
        Optional<ButtonType> resposta = alerta.showAndWait();
        return resposta.isPresent() && resposta.get() == ButtonType.YES;
    }

    public static Optional<String> perguntar(String titulo, String mensagem) {
        TextInputDialog dialogo = new TextInputDialog();
        dialogo.setTitle("FOLIUM");
        dialogo.setHeaderText(titulo);
        dialogo.setContentText(mensagem);
        return dialogo.showAndWait();
    }
}
