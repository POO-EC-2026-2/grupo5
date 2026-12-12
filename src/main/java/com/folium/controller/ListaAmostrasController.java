package com.folium.controller;

import com.folium.model.Amostra;
import com.folium.util.Dados;
import com.folium.util.Formularios;
import com.folium.util.Sessao;
import com.folium.util.Status;
import com.folium.util.Telas;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class ListaAmostrasController {

    @FXML
    private Label labelTitulo;
    @FXML
    private Label labelDica;
    @FXML
    private TextField campoBusca;
    @FXML
    private TableView<Amostra> tabela;
    @FXML
    private TableColumn<Amostra, Number> colCodigo;
    @FXML
    private TableColumn<Amostra, String> colTipo;
    @FXML
    private TableColumn<Amostra, String> colMunicipio;
    @FXML
    private TableColumn<Amostra, String> colDiagnostico;
    @FXML
    private TableColumn<Amostra, String> colStatus;

    @FXML
    private Button botaoEditar;
    @FXML
    private Button botaoExcluir;
    @FXML
    private Button botaoReceber;
    @FXML
    private Button botaoDescartar;

    @FXML
    private void initialize() {
        colCodigo.setCellValueFactory(c -> new SimpleIntegerProperty(c.getValue().getCodigoAmostra()));
        colTipo.setCellValueFactory(c -> new SimpleStringProperty(Formularios.tipoDe(c.getValue())));
        colMunicipio.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getMunicipioColeta()));
        colDiagnostico.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getTipoDiagnostico()));
        colStatus.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getStatus()));

        boolean coletor = Sessao.ehColetor();
        mostrarBotao(botaoEditar, coletor);
        mostrarBotao(botaoExcluir, coletor);
        mostrarBotao(botaoReceber, !coletor);
        mostrarBotao(botaoDescartar, !coletor);

        if (coletor) {
            labelTitulo.setText("Minhas amostras");
            labelDica.setText("Você só pode editar ou excluir amostras que o laboratório ainda não recebeu.");
        } else {
            labelTitulo.setText("Amostras do laboratório");
            labelDica.setText("Selecione uma amostra para receber ou descartar.");
        }

        carregarTabela();
        campoBusca.textProperty().addListener((obs, antigo, novo) -> carregarTabela());
    }

    private void mostrarBotao(Button botao, boolean mostrar) {
        botao.setVisible(mostrar);
        botao.setManaged(mostrar);
    }

    private void carregarTabela() {
        String busca = campoBusca.getText().trim().toLowerCase();
        String nome = Sessao.getUsuarioLogado().getNome();

        List<Amostra> lista = new ArrayList<>();
        for (Amostra a : Dados.getAmostras().listarTodas()) {
            if (Sessao.ehColetor() && !nome.equals(a.getResponsavelColeta())) {
                continue;
            }
            String texto = (a.getCodigoAmostra() + " " + a.getMunicipioColeta() + " "
                    + a.getTipoDiagnostico() + " " + a.getStatus() + " " + Formularios.tipoDe(a)).toLowerCase();
            if (texto.contains(busca)) {
                lista.add(a);
            }
        }
        lista.sort(Comparator.comparingInt(Amostra::getCodigoAmostra));
        tabela.setItems(FXCollections.observableArrayList(lista));
        tabela.refresh();
    }

    private Amostra amostraSelecionada() {
        Amostra a = tabela.getSelectionModel().getSelectedItem();
        if (a == null) {
            Telas.aviso("Selecione uma amostra na tabela primeiro.");
        }
        return a;
    }

    @FXML
    private void editar() {
        Amostra a = amostraSelecionada();
        if (a == null) {
            return;
        }
        if (!a.getStatus().equals(Status.COLETADA)) {
            Telas.aviso("Essa amostra já foi recebida pelo laboratório e não pode mais ser editada.");
            return;
        }
        RegistroEntradaAmostraController tela = Telas.abrir(tabela, "RegistroEntradaAmostra.fxml");
        if (tela != null) {
            tela.editar(a);
        }
    }

    @FXML
    private void excluir() {
        Amostra a = amostraSelecionada();
        if (a == null) {
            return;
        }
        if (!a.getStatus().equals(Status.COLETADA)) {
            Telas.aviso("Essa amostra já foi recebida pelo laboratório e não pode mais ser excluída.");
            return;
        }
        if (Telas.confirmar("Excluir a amostra #" + a.getCodigoAmostra() + "?")) {
            Dados.getAmostras().remover(a.getCodigoAmostra());
            carregarTabela();
        }
    }

    @FXML
    private void receber() {
        Amostra a = amostraSelecionada();
        if (a == null) {
            return;
        }
        if (!a.getStatus().equals(Status.COLETADA)) {
            Telas.aviso("Só dá para receber amostras com status \"" + Status.COLETADA + "\". Status atual: \"" + a.getStatus() + "\".");
            carregarTabela();
            return;
        }
        try {
            a.receber(Sessao.getUsuarioLogado().getNome());
            Dados.getAmostras().atualizar(a);
            carregarTabela();
        } catch (IllegalArgumentException | IllegalStateException e) {
            Telas.erro(e.getMessage());
        }
    }

    @FXML
    private void descartar() {
        Amostra a = amostraSelecionada();
        if (a == null) {
            return;
        }
        if (a.getStatus().equals(Status.DESCARTADA)) {
            Telas.aviso("Essa amostra já foi descartada.");
            return;
        }
        Optional<String> destino = Telas.perguntar("Descartar amostra #" + a.getCodigoAmostra(), "Destinação final:");
        if (destino.isEmpty()) {
            return; 
        }
        if (destino.get().isBlank()) {
            Telas.aviso("Informe a destinação final do descarte.");
            return;
        }
        try {
            a.registrarDescarte(destino.get().trim());
            Dados.getAmostras().atualizar(a);
            carregarTabela();
        } catch (IllegalArgumentException | IllegalStateException e) {
            Telas.erro(e.getMessage());
        }
    }

    @FXML
    private void verRelatorio() {
        Amostra a = amostraSelecionada();
        if (a == null) {
            return;
        }
        VisualizaRelatorioController tela = Telas.abrir(tabela, "VisualizaRelatorio.fxml");
        if (tela != null) {
            tela.mostrar(a);
        }
    }

    @FXML
    private void voltar() {
        Telas.voltarAoMenu(tabela);
    }
}
