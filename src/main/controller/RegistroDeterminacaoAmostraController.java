package com.folium.controller;

import com.folium.model.Amostra;
import com.folium.model.Determinacao;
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

public class RegistroDeterminacaoAmostraController {

    @FXML
    private ComboBox<Amostra> comboAmostra;
    @FXML
    private Label labelAviso;
    @FXML
    private DatePicker dataInicio;
    @FXML
    private DatePicker dataFim;
    @FXML
    private TextField campoComposto;
    @FXML
    private TextField campoResultado;

    @FXML
    private void initialize() {
        carregarAmostras();
    }

    private void carregarAmostras() {
        List<Amostra> lista = Formularios.amostrasComStatus(Status.EXTRAIDA);
        Formularios.prepararCombo(comboAmostra, lista);
        if (lista.isEmpty()) {
            labelAviso.setText("Nenhuma amostra extraída esperando determinação.");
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
            String composto = Formularios.exigir(campoComposto.getText(), "Composto alvo");
            String resultado = Formularios.exigir(campoResultado.getText(), "Resultado");

            String analista = Sessao.getUsuarioLogado().getNome();
            amostra.registrarDeterminacao(new Determinacao(inicio, fim, analista, amostra, composto, resultado));
            Dados.getAmostras().atualizar(amostra);

            Telas.info("Determinação da amostra #" + amostra.getCodigoAmostra() + " registrada!");
            limpar();
            carregarAmostras();
        } catch (IllegalArgumentException | IllegalStateException e) {
            Telas.erro(e.getMessage());
        }
    }

    private void limpar() {
        dataInicio.setValue(null);
        dataFim.setValue(null);
        campoComposto.clear();
        campoResultado.clear();
    }

    @FXML
    private void voltar() {
        Telas.voltarAoMenu(comboAmostra);
    }
}
