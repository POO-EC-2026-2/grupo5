package com.folium.util;

import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.TextInputDialog;

import java.util.Optional;

// Funções para trocar de tela e mostrar mensagens.
public class Telas {

    // Troca a tela atual pela tela do arquivo FXML indicado.
    // "origem" pode ser qualquer componente da tela atual (um botão, um label...).
    // Devolve o controller da tela nova, para dar para passar dados para ela.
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

    // Volta para o menu de acordo com quem está logado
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

    // Pergunta Sim/Não. Devolve true se clicou em Sim
    public static boolean confirmar(String mensagem) {
        Alert alerta = new Alert(Alert.AlertType.CONFIRMATION, mensagem, ButtonType.YES, ButtonType.NO);
        alerta.setTitle("FOLIUM");
        alerta.setHeaderText(null);
        Optional<ButtonType> resposta = alerta.showAndWait();
        return resposta.isPresent() && resposta.get() == ButtonType.YES;
    }

    // Abre uma janelinha pedindo um texto
    public static Optional<String> perguntar(String titulo, String mensagem) {
        TextInputDialog dialogo = new TextInputDialog();
        dialogo.setTitle("FOLIUM");
        dialogo.setHeaderText(titulo);
        dialogo.setContentText(mensagem);
        return dialogo.showAndWait();
    }
}
