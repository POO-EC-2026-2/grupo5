package com.folium.controller;

import com.folium.model.Amostra;
import com.folium.model.Usuario;
import com.folium.util.Dados;
import com.folium.util.Sessao;
import com.folium.util.Status;
import com.folium.util.Telas;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class MenuColetorController {

    @FXML
    private Label labelUsuario;
    @FXML
    private Label labelTotal;
    @FXML
    private Label labelAguardando;
    @FXML
    private Label labelConcluidas;

    @FXML
    private void initialize() {
        Usuario usuario = Sessao.getUsuarioLogado();
        labelUsuario.setText(usuario.getNome() + "  (coletor)");

        // Conta só as amostras que esse coletor enviou
        int total = 0;
        int aguardando = 0;
        int concluidas = 0;
        for (Amostra a : Dados.getAmostras().listarTodas()) {
            if (usuario.getNome().equals(a.getResponsavelColeta())) {
                total++;
                if (a.getStatus().equals(Status.COLETADA)) {
                    aguardando++;
                }
                if (a.getStatus().equals(Status.CONCLUIDA)) {
                    concluidas++;
                }
            }
        }
        labelTotal.setText("Amostras enviadas: " + total);
        labelAguardando.setText("Aguardando o laboratório receber: " + aguardando);
        labelConcluidas.setText("Com análise concluída: " + concluidas);
    }

    @FXML
    private void novaAmostra() {
        Telas.abrir(labelUsuario, "RegistroEntradaAmostra.fxml");
    }

    @FXML
    private void verAmostras() {
        Telas.abrir(labelUsuario, "ListaAmostras.fxml");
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
