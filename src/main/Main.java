package com.folium.model;

import java.io.Serializable;

public abstract class Analise implements Serializable {
    private static final long serialVersionUID = 1L;

    private String dataInicio;
    private String dataFim;
    private String analista;
    private Amostra amostra;

    public Analise(String dataInicio, String dataFim, String analista, Amostra amostra) {
        if (dataInicio == null || dataInicio.isBlank()) {
            throw new IllegalArgumentException("Data de início é obrigatória");
        }
        if (dataFim == null || dataFim.isBlank()) {
            throw new IllegalArgumentException("Data de fim é obrigatória");
        }
        if (analista == null || analista.isBlank()) {
            throw new IllegalArgumentException("Analista é obrigatório");
        }
        if (amostra == null) {
            throw new IllegalArgumentException("Amostra é obrigatória");
        }
        this.dataInicio = dataInicio;
        this.dataFim = dataFim;
        this.analista = analista;
        this.amostra = amostra;
    }

    public abstract String getResumo();

    public String getdataInicio() { return dataInicio; }
    public String getdataFim() { return dataFim; }
    public String getanalista() { return analista; }
    public Amostra getAmostra() { return amostra; }
}
