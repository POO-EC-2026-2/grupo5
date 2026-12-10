package com.folium.model;

import java.io.Serializable;

// Novo - "implements Serializable" permite salvar a amostra em arquivo
public abstract class Amostra implements Serializable {
    private static final long serialVersionUID = 1L;

    private int codigoAmostra;
    private String tipoDiagnostico;
    private String municipioColeta;
    private String responsavelColeta;
    private String coordenadasColeta;
    private String destinacaoFinal;

    private String status;
    private String analistaResponsavel;
    private Processamento processamento;
    private Extracao extracao;
    private Determinacao determinacao;

    public Amostra(
        int codigoAmostra,
        String tipoDiagnostico,
        String municipioColeta,
        String responsavelColeta,
        String coordenadasColeta,
        String destinacaoFinal
    ) {
        setCodigoAmostra(codigoAmostra);
        this.tipoDiagnostico = tipoDiagnostico;
        this.municipioColeta = municipioColeta;
        this.responsavelColeta = responsavelColeta;
        this.coordenadasColeta = coordenadasColeta;
        this.destinacaoFinal = destinacaoFinal;
        this.status = "Coletada e Enviada";
    }
    //Correção do t01 - Analista vazio ou nulo passa a não ser permitido
    public void receber(String analistaResponsavel) {
        if (analistaResponsavel == null || analistaResponsavel.isBlank()){
            throw new IllegalArgumentException("Analista responsável é obrigatório");
        }
        this.analistaResponsavel = analistaResponsavel;
        this.status = "Recebida";
    }

    public void registrarProcessamento(Processamento processamento) {
        this.processamento = processamento;
        this.status = "Processada";
    }

    //Correção do t06 - A extração agora exige que o processamento já tenha sido registrado
    public void registrarExtracao(Extracao extracao) {
        if (this.processamento == null) {
            throw new IllegalStateException("Extração exige processamento prévio");
        }
        this.extracao = extracao;
        this.status = "Extraída";
    }

    public void registrarDeterminacao(Determinacao determinacao) {
        this.determinacao = determinacao;
        this.status = "Determinação Concluída";
    }

    public void registrarDescarte(String destinacaoFinal) {
        this.destinacaoFinal = destinacaoFinal;
        this.status = "Descartada";
    }

    public String gerarRelatorio() {
        return String.join(
            System.lineSeparator(),
            "=== Relatório da Amostra #" + codigoAmostra + " ===",
            "Status: " + status,
            "Diagnóstico: " + tipoDiagnostico,
            "Município: " + municipioColeta + " | Coordenadas: " + coordenadasColeta,
            "Coletor: " + responsavelColeta,
            "Analista Recebimento: " + (analistaResponsavel != null ? analistaResponsavel : "Pendente"),
            "Processamento: " + (processamento != null ? processamento.getResumo() : "Pendente"),
            "Extração: " + (extracao != null ? extracao.getResumo() : "Pendente"),
            "Determinação: " + (determinacao != null ? determinacao.getResumo() : "Pendente"),
            "Destinação Final: " + destinacaoFinal,
            getDetalhesEspecificos()
        );
    }

    public abstract String getDetalhesEspecificos();

    public int getCodigoAmostra() { return codigoAmostra; }

    //Correção t08 - Código menor ou igual a 0 passa a não ser permitido, antes só imprimia um aviso mas permitia o código
    public void setCodigoAmostra(int codigoAmostra) {
        if (codigoAmostra <= 0) {
            throw new IllegalArgumentException("Código inválido: deve ser maior que 0");
        }
        this.codigoAmostra = codigoAmostra;
    }

    public String getTipoDiagnostico() { return tipoDiagnostico; }
    public String getMunicipioColeta() { return municipioColeta; }
    public String getResponsavelColeta() { return responsavelColeta; }
    public String getCoordenadasColeta() { return coordenadasColeta; }
    public String getDestinacaoFinal() { return destinacaoFinal; }
    public String getStatus() { return status; }

    // Novo - getters que a tela de relatório vai precisar
    public String getAnalistaResponsavel() { return analistaResponsavel; }
    public Processamento getProcessamento() { return processamento; }
    public Extracao getExtracao() { return extracao; }
    public Determinacao getDeterminacao() { return determinacao; }

    // Novo - setters usados na ATUALIZAÇÃO (o U do CRUD)
    // Todos recusam texto nulo ou vazio
    public void setTipoDiagnostico(String tipoDiagnostico) {
        validarTexto(tipoDiagnostico, "Tipo de diagnóstico");
        this.tipoDiagnostico = tipoDiagnostico;
    }

    public void setMunicipioColeta(String municipioColeta) {
        validarTexto(municipioColeta, "Município");
        this.municipioColeta = municipioColeta;
    }

    public void setResponsavelColeta(String responsavelColeta) {
        validarTexto(responsavelColeta, "Responsável pela coleta");
        this.responsavelColeta = responsavelColeta;
    }

    public void setCoordenadasColeta(String coordenadasColeta) {
        validarTexto(coordenadasColeta, "Coordenadas");
        this.coordenadasColeta = coordenadasColeta;
    }

    public void setDestinacaoFinal(String destinacaoFinal) {
        validarTexto(destinacaoFinal, "Destinação final");
        this.destinacaoFinal = destinacaoFinal;
    }

    // Método auxiliar para não repetir o mesmo "if" em todos os setters
    private void validarTexto(String valor, String nomeDoCampo) {
        if (valor == null || valor.isBlank()) {
            throw new IllegalArgumentException(nomeDoCampo + " é obrigatório");
        }
    }
}
