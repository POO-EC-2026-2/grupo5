package com.folium.controller;

import com.folium.model.Amostra;
import com.folium.util.Dados;
import com.folium.util.Formularios;
import com.folium.util.Sessao;
import com.folium.util.Telas;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextArea;
import javafx.stage.FileChooser;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class VisualizaRelatorioController {

    @FXML
    private ComboBox<Amostra> comboAmostra;
    @FXML
    private TextArea areaRelatorio;
    @FXML
    private Button botaoExportarTodos;

    @FXML
    private void initialize() {
        // coletor só enxerga as amostras dele
        String nome = Sessao.getUsuarioLogado().getNome();
        List<Amostra> lista = new ArrayList<>();
        for (Amostra a : Dados.getAmostras().listarTodas()) {
            if (!Sessao.ehColetor() || nome.equals(a.getResponsavelColeta())) {
                lista.add(a);
            }
        }
        lista.sort(Comparator.comparingInt(Amostra::getCodigoAmostra));
        Formularios.prepararCombo(comboAmostra, lista);

        // o texto muda sempre que a pessoa escolher outra amostra
        comboAmostra.valueProperty().addListener((obs, antiga, nova) -> {
            if (nova == null) {
                areaRelatorio.clear();
            } else {
                areaRelatorio.setText(nova.gerarRelatorio());
            }
        });

        // exportar tudo é coisa do laboratório
        botaoExportarTodos.setVisible(!Sessao.ehColetor());
        botaoExportarTodos.setManaged(!Sessao.ehColetor());
    }

    // A lista de amostras chama este método para já abrir com uma amostra escolhida
    public void mostrar(Amostra amostra) {
        comboAmostra.setValue(amostra);
    }

    @FXML
    private void salvarRelatorio() {
        Amostra amostra = comboAmostra.getValue();
        if (amostra == null) {
            Telas.aviso("Escolha uma amostra primeiro.");
            return;
        }
        FileChooser escolha = new FileChooser();
        escolha.setTitle("Salvar relatório");
        escolha.setInitialFileName("relatorio_amostra_" + amostra.getCodigoAmostra() + ".txt");
        escolha.getExtensionFilters().add(new FileChooser.ExtensionFilter("Arquivo de texto", "*.txt"));
        File arquivo = escolha.showSaveDialog(areaRelatorio.getScene().getWindow());
        if (arquivo == null) {
            return; // cancelou
        }
        try {
            Files.writeString(arquivo.toPath(), amostra.gerarRelatorio());
            Telas.info("Relatório salvo em:\n" + arquivo.getAbsolutePath());
        } catch (IOException e) {
            Telas.erro("Não foi possível salvar o arquivo: " + e.getMessage());
        }
    }

    @FXML
    private void exportarTodos() {
        FileChooser escolha = new FileChooser();
        escolha.setTitle("Exportar relatórios de todas as amostras");
        escolha.setInitialFileName("relatorios.txt");
        escolha.getExtensionFilters().add(new FileChooser.ExtensionFilter("Arquivo de texto", "*.txt"));
        File arquivo = escolha.showSaveDialog(areaRelatorio.getScene().getWindow());
        if (arquivo == null) {
            return;
        }
        try {
            Dados.getAmostras().exportarRelatoriosTxt(arquivo.getAbsolutePath());
            Telas.info("Relatórios salvos em:\n" + arquivo.getAbsolutePath());
        } catch (IllegalStateException e) {
            Telas.erro(e.getMessage());
        }
    }

    @FXML
    private void voltar() {
        Telas.voltarAoMenu(comboAmostra);
    }
}
