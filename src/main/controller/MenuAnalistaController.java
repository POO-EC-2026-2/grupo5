package com.folium.controller;

import com.folium.model.Amostra;
import com.folium.model.Usuario;
import com.folium.util.Dados;
import com.folium.util.Sessao;
import com.folium.util.Status;
import com.folium.util.Telas;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class MenuAnalistaController {

    @FXML
    private Label labelUsuario;
    @FXML
    private Label labelParaReceber;
    @FXML
    private Label labelEmAndamento;
    @FXML
    private Label labelConcluidas;
    @FXML
    private Label labelDescartadas;

    @FXML
    private void initialize() {
        Usuario usuario = Sessao.getUsuarioLogado();
        labelUsuario.setText(usuario.getNome() + "  (analista)");

        int paraReceber = 0;
        int emAndamento = 0;
        int concluidas = 0;
        int descartadas = 0;
        for (Amostra a : Dados.getAmostras().listarTodas()) {
            String status = a.getStatus();
            if (status.equals(Status.COLETADA)) {
                paraReceber++;
            } else if (status.equals(Status.CONCLUIDA)) {
                concluidas++;
            } else if (status.equals(Status.DESCARTADA)) {
                descartadas++;
            } else {
                // Recebida, Processada ou Extraída
                emAndamento++;
            }
        }
        labelParaReceber.setText("Chegando ao laboratório (para receber): " + paraReceber);
        labelEmAndamento.setText("Em análise: " + emAndamento);
        labelConcluidas.setText("Análise concluída: " + concluidas);
        labelDescartadas.setText("Descartadas: " + descartadas);
    }

    @FXML
    private void verAmostras() {
        Telas.abrir(labelUsuario, "ListaAmostras.fxml");
    }

    @FXML
    private void abrirProcessamento() {
        Telas.abrir(labelUsuario, "RegistroProcessamentoAmostra.fxml");
    }

    @FXML
    private void abrirExtracao() {
        Telas.abrir(labelUsuario, "RegistroExtracaoAmostra.fxml");
    }

    @FXML
    private void abrirDeterminacao() {
        Telas.abrir(labelUsuario, "RegistroDeterminacaoAmostra.fxml");
    }

    @FXML
    private void verRelatorios() {
        Telas.abrir(labelUsuario, "VisualizaRelatorio.fxml");
    }

    @FXML
    private void sair() {
        Telas.sair(labelUsuario);
    }
}
