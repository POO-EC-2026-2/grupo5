package com.folium.controller;

import com.folium.model.Amostra;
import com.folium.model.AmostraFolha;
import com.folium.model.AmostraSolo;
import com.folium.util.Dados;
import com.folium.util.Formularios;
import com.folium.util.Sessao;
import com.folium.util.Telas;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;

public class RegistroEntradaAmostraController {

    @FXML
    private Label labelTitulo;
    @FXML
    private Label labelResponsavel;
    @FXML
    private TextField campoCodigo;
    @FXML
    private ChoiceBox<String> escolhaTipo;
    @FXML
    private TextField campoDiagnostico;
    @FXML
    private TextField campoMunicipio;
    @FXML
    private TextField campoCoordenadas;
    @FXML
    private TextField campoDestinacao;

    @FXML
    private VBox painelFolha;
    @FXML
    private TextField campoArea;
    @FXML
    private TextField campoMaturacao;

    @FXML
    private VBox painelSolo;
    @FXML
    private TextField campoProfundidade;
    @FXML
    private TextField campoTipoSolo;
    @FXML
    private TextField campoUmidade;

    @FXML
    private Button botaoSalvar;
    @FXML
    private Button botaoLimpar;

    private Amostra amostraEditada = null;

    @FXML
    private void initialize() {
        labelResponsavel.setText("Responsável pela coleta: " + Sessao.getUsuarioLogado().getNome());

        escolhaTipo.getItems().addAll("Folha", "Solo");
        escolhaTipo.setValue("Folha");
        escolhaTipo.valueProperty().addListener((obs, antigo, novo) -> mostrarPainelDoTipo());
        mostrarPainelDoTipo();
    }

    private void mostrarPainelDoTipo() {
        boolean folha = "Folha".equals(escolhaTipo.getValue());
        painelFolha.setVisible(folha);
        painelFolha.setManaged(folha);
        painelSolo.setVisible(!folha);
        painelSolo.setManaged(!folha);
    }

    public void editar(Amostra amostra) {
        this.amostraEditada = amostra;

        labelTitulo.setText("Editar amostra #" + amostra.getCodigoAmostra());
        botaoSalvar.setText("Salvar alterações");
        botaoLimpar.setVisible(false);
        botaoLimpar.setManaged(false);

        // o código e o tipo não podem mudar
        campoCodigo.setText(String.valueOf(amostra.getCodigoAmostra()));
        campoCodigo.setDisable(true);
        escolhaTipo.setValue(Formularios.tipoDe(amostra));
        escolhaTipo.setDisable(true);

        campoDiagnostico.setText(amostra.getTipoDiagnostico());
        campoMunicipio.setText(amostra.getMunicipioColeta());
        campoCoordenadas.setText(amostra.getCoordenadasColeta());
        campoDestinacao.setText(amostra.getDestinacaoFinal());

        if (amostra instanceof AmostraFolha) {
            AmostraFolha folha = (AmostraFolha) amostra;
            campoArea.setText(String.valueOf(folha.getAreaFoliarCm2()));
            campoMaturacao.setText(folha.getEstagioMaturacao());
        } else {
            AmostraSolo solo = (AmostraSolo) amostra;
            campoProfundidade.setText(String.valueOf(solo.getProfundidadeCm()));
            campoTipoSolo.setText(solo.getTipoSolo());
            campoUmidade.setText(String.valueOf(solo.getUmidadePercentual()));
        }
    }

    @FXML
    private void salvar() {
        try {
            int codigo = Formularios.lerInteiro(campoCodigo.getText(), "Código");
            String diagnostico = Formularios.exigir(campoDiagnostico.getText(), "Tipo de diagnóstico");
            String municipio = Formularios.exigir(campoMunicipio.getText(), "Município");
            String coordenadas = Formularios.exigir(campoCoordenadas.getText(), "Coordenadas");
            String destinacao = Formularios.exigir(campoDestinacao.getText(), "Destinação final");

            boolean folha = "Folha".equals(escolhaTipo.getValue());
            double area = 0;
            String maturacao = "";
            double profundidade = 0;
            String tipoSolo = "";
            double umidade = 0;

            if (folha) {
                area = Formularios.lerDecimal(campoArea.getText(), "Área foliar");
                maturacao = Formularios.exigir(campoMaturacao.getText(), "Estágio de maturação");
                if (area <= 0) {
                    throw new IllegalArgumentException("Área foliar deve ser maior que 0.");
                }
            } else {
                profundidade = Formularios.lerDecimal(campoProfundidade.getText(), "Profundidade");
                tipoSolo = Formularios.exigir(campoTipoSolo.getText(), "Tipo de solo");
                umidade = Formularios.lerDecimal(campoUmidade.getText(), "Umidade");
                if (profundidade < 0) {
                    throw new IllegalArgumentException("Profundidade não pode ser negativa.");
                }
                if (umidade < 0 || umidade > 100) {
                    throw new IllegalArgumentException("Umidade deve estar entre 0% e 100%.");
                }
            }

            if (amostraEditada == null) {
                // cadastra
                String coletor = Sessao.getUsuarioLogado().getNome();
                Amostra nova;
                if (folha) {
                    nova = new AmostraFolha(codigo, diagnostico, municipio, coletor, coordenadas, destinacao, area, maturacao);
                } else {
                    nova = new AmostraSolo(codigo, diagnostico, municipio, coletor, coordenadas, destinacao, profundidade, tipoSolo, umidade);
                }
                Dados.getAmostras().salvar(nova);
                Telas.info("Amostra #" + codigo + " cadastrada com sucesso!");
                limpar();
            } else {
                // edita
                amostraEditada.setTipoDiagnostico(diagnostico);
                amostraEditada.setMunicipioColeta(municipio);
                amostraEditada.setCoordenadasColeta(coordenadas);
                amostraEditada.setDestinacaoFinal(destinacao);

                if (amostraEditada instanceof AmostraFolha) {
                    AmostraFolha amostraFolha = (AmostraFolha) amostraEditada;
                    amostraFolha.setAreaFoliarCm2(area);
                    amostraFolha.setEstagioMaturacao(maturacao);
                } else {
                    AmostraSolo amostraSolo = (AmostraSolo) amostraEditada;
                    amostraSolo.setProfundidadeCm(profundidade);
                    amostraSolo.setTipoSolo(tipoSolo);
                    amostraSolo.setUmidadePercentual(umidade);
                }

                Dados.getAmostras().atualizar(amostraEditada);
                Telas.info("Amostra #" + codigo + " atualizada!");
                Telas.abrir(campoCodigo, "ListaAmostras.fxml");
            }
        } catch (IllegalArgumentException | IllegalStateException e) {
            Telas.erro(e.getMessage());
        }
    }

    @FXML
    private void limpar() {
        campoCodigo.clear();
        campoDiagnostico.clear();
        campoMunicipio.clear();
        campoCoordenadas.clear();
        campoDestinacao.clear();
        campoArea.clear();
        campoMaturacao.clear();
        campoProfundidade.clear();
        campoTipoSolo.clear();
        campoUmidade.clear();
        campoCodigo.requestFocus();
    }

    @FXML
    private void voltar() {
        if (amostraEditada != null) {
            Telas.abrir(campoCodigo, "ListaAmostras.fxml");
        } else {
            Telas.voltarAoMenu(campoCodigo);
        }
    }
}
