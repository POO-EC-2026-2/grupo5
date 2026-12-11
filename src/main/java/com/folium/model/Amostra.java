package com.folium.model;

import java.io.Serializable;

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
        setTipoDiagnostico(tipoDiagnostico);
        setMunicipioColeta(municipioColeta);
        setResponsavelColeta(responsavelColeta);
        setCoordenadasColeta(coordenadasColeta);
        setDestinacaoFinal(destinacaoFinal);
        this.status = "Coletada e Enviada";
    }

    //Correção do t01 - Analista vazio ou nulo passa a não ser permitido
    public void receber(String analistaResponsavel) {
        validarTexto(analistaResponsavel, "Analista responsável");
        if (!"Coletada e Enviada".equals(this.status)) {
            throw new IllegalStateException("Só é possível receber amostras com status \"Coletada e Enviada\"");
        }
        this.analistaResponsavel = analistaResponsavel;
        this.status = "Recebida";
    }

    public void registrarProcessamento(Processamento processamento) {
        if (processamento == null) {
            throw new IllegalArgumentException("Processamento não pode ser nulo");
        }
        if (!"Recebida".equals(this.status)) {
            throw new IllegalStateException("Processamento exige que a amostra tenha sido recebida");
        }
        this.processamento = processamento;
        this.status = "Processada";
    }

    //Correção do t06 - A extração agora exige que o processamento já tenha sido registrado
    public void registrarExtracao(Extracao extracao) {
        if (extracao == null) {
            throw new IllegalArgumentException("Extração não pode ser nula");
        }
        if (!"Processada".equals(this.status) || this.processamento == null) {
            throw new IllegalStateException("Extração exige processamento prévio");
        }
        this.extracao = extracao;
        this.status = "Extraída";
    }

    public void registrarDeterminacao(Determinacao determinacao) {
        if (determinacao == null) {
            throw new IllegalArgumentException("Determinação não pode ser nula");
        }
        if (!"Extraída".equals(this.status) || this.extracao == null) {
            throw new IllegalStateException("Determinação exige extração prévia");
        }
        this.determinacao = determinacao;
        this.status = "Determinação Concluída";
    }

    public void registrarDescarte(String destinacaoFinal) {
        validarTexto(destinacaoFinal, "Destinação final");
        if ("Descartada".equals(this.status)) {
            throw new IllegalStateException("Essa amostra já foi descartada");
        }
        if ("Determinação Concluída".equals(this.status)) {
            throw new IllegalStateException("Amostra com determinação concluída não pode ser descartada");
        }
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

    public String getAnalistaResponsavel() { return analistaResponsavel; }
    public Processamento getProcessamento() { return processamento; }
    public Extracao getExtracao() { return extracao; }
    public Determinacao getDeterminacao() { return determinacao; }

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

    private void validarTexto(String valor, String nomeDoCampo) {
        if (valor == null || valor.isBlank()) {
            throw new IllegalArgumentException(nomeDoCampo + " é obrigatório");
        }
    }
}
