package com.folium.model;

import java.io.Serializable;

public abstract class Analise implements Serializable {
    private static final long serialVersionUID = 1L;

    private String dataInicio;
    private String dataFim;
    private String analista;
    private Amostra amostra;

    public Analise(String dataInicio, String dataFim, String analista, Amostra amostra) {
        validarTexto(dataInicio, "Data de início");
        validarTexto(dataFim, "Data de fim");
        validarTexto(analista, "Analista");
        if (amostra == null) {
            throw new IllegalArgumentException("Amostra é obrigatória");
        }
        this.dataInicio = dataInicio;
        this.dataFim = dataFim;
        this.analista = analista;
        this.amostra = amostra;
    }

    protected static void validarTexto(String valor, String nomeDoCampo) {
        if (valor == null || valor.isBlank()) {
            throw new IllegalArgumentException(nomeDoCampo + " é obrigatório");
        }
    }

    public abstract String getResumo();

    public String getdataInicio() { return dataInicio; }
    public String getdataFim() { return dataFim; }
    public String getanalista() { return analista; }
    public Amostra getAmostra() { return amostra; }
}
