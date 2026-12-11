package com.folium.controller;

import com.folium.model.Amostra;
import com.folium.model.Extracao;
import com.folium.util.Dados;
import com.folium.util.Formularios;
import com.folium.util.Sessao;
import com.folium.util.Status;
import com.folium.util.Telas;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import java.util.List;

// UC4 - extração, só para amostras que já foram processadas
public class RegistroExtracaoAmostraController {

    @FXML
    private ComboBox<Amostra> comboAmostra;
    @FXML
    private Label labelAviso;
    @FXML
    private DatePicker dataInicio;
    @FXML
    private DatePicker dataFim;
    @FXML
    private TextField campoSolvente;
    @FXML
    private TextField campoRendimento;

    @FXML
    private void initialize() {
        carregarAmostras();
    }

    private void carregarAmostras() {
        List<Amostra> lista = Formularios.amostrasComStatus(Status.PROCESSADA);
        Formularios.prepararCombo(comboAmostra, lista);
        if (lista.isEmpty()) {
            labelAviso.setText("Nenhuma amostra processada esperando extração.");
        } else {
            labelAviso.setText("");
        }
    }

    @FXML
    private void salvar() {
        try {
            Amostra amostra = comboAmostra.getValue();
            if (amostra == null) {
                throw new IllegalArgumentException("Escolha uma amostra.");
            }
            String inicio = Formularios.lerData(dataInicio, "Data de início");
            String fim = Formularios.lerData(dataFim, "Data de fim");
            Formularios.conferirPeriodo(dataInicio, dataFim);
            String solvente = Formularios.exigir(campoSolvente.getText(), "Solvente");
            double rendimento = Formularios.lerDecimal(campoRendimento.getText(), "Rendimento");
            if (rendimento < 0 || rendimento > 100) {
                throw new IllegalArgumentException("Rendimento deve estar entre 0% e 100%.");
            }

            String analista = Sessao.getUsuarioLogado().getNome();
            amostra.registrarExtracao(new Extracao(inicio, fim, analista, amostra, solvente, rendimento));
            Dados.getAmostras().atualizar(amostra);

            Telas.info("Extração da amostra #" + amostra.getCodigoAmostra() + " registrada!");
            limpar();
            carregarAmostras();
        } catch (IllegalArgumentException | IllegalStateException e) {
            Telas.erro(e.getMessage());
        }
    }

    private void limpar() {
        dataInicio.setValue(null);
        dataFim.setValue(null);
        campoSolvente.clear();
        campoRendimento.clear();
    }

    @FXML
    private void voltar() {
        Telas.voltarAoMenu(comboAmostra);
    }
}
