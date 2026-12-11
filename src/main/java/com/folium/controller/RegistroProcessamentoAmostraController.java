package com.folium.controller;

import com.folium.model.Amostra;
import com.folium.model.Processamento;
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

public class RegistroProcessamentoAmostraController {

    @FXML
    private ComboBox<Amostra> comboAmostra;
    @FXML
    private Label labelAviso;
    @FXML
    private DatePicker dataInicio;
    @FXML
    private DatePicker dataFim;
    @FXML
    private TextField campoMetodo;
    @FXML
    private TextField campoTemperatura;

    @FXML
    private void initialize() {
        carregarAmostras();
    }

    private void carregarAmostras() {
        List<Amostra> lista = Formularios.amostrasComStatus(Status.RECEBIDA);
        Formularios.prepararCombo(comboAmostra, lista);
        if (lista.isEmpty()) {
            labelAviso.setText("Nenhuma amostra recebida esperando processamento.");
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
            String metodo = Formularios.exigir(campoMetodo.getText(), "Método");
            double temperatura = Formularios.lerDecimal(campoTemperatura.getText(), "Temperatura");
            if (temperatura < -273.15) {
                throw new IllegalArgumentException("Temperatura não pode ser menor que -273,15 °C.");
            }

            String analista = Sessao.getUsuarioLogado().getNome();
            amostra.registrarProcessamento(new Processamento(inicio, fim, analista, amostra, metodo, temperatura));
            Dados.getAmostras().atualizar(amostra);

            Telas.info("Processamento da amostra #" + amostra.getCodigoAmostra() + " registrado!");
            limpar();
            carregarAmostras();
        } catch (IllegalArgumentException | IllegalStateException e) {
            Telas.erro(e.getMessage());
        }
    }

    private void limpar() {
        dataInicio.setValue(null);
        dataFim.setValue(null);
        campoMetodo.clear();
        campoTemperatura.clear();
    }

    @FXML
    private void voltar() {
        Telas.voltarAoMenu(comboAmostra);
    }
}
