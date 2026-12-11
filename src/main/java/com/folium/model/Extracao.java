package com.folium.model;

public class Extracao extends Analise {
    private static final long serialVersionUID = 1L;

    private String solvente;
    private double rendimentoPercentual;

    public Extracao(String dataInicio, String dataFim, String analista, Amostra amostra, String solvente, double rendimentoPercentual) {
        super(dataInicio, dataFim, analista, amostra);
        validarTexto(solvente, "Solvente");
        if (Double.isNaN(rendimentoPercentual) || rendimentoPercentual < 0 || rendimentoPercentual > 100) {
            throw new IllegalArgumentException("Rendimento deve estar entre 0% e 100%");
        }
        this.solvente = solvente;
        this.rendimentoPercentual = rendimentoPercentual;
    }

    public String getSolvente() { return solvente; }
    public double getRendimentoPercentual() { return rendimentoPercentual; }

    @Override
    public String getResumo() {
        return "Amostra #" + getAmostra().getCodigoAmostra()
            + " | Solvente: " + solvente + " | Rendimento: " + rendimentoPercentual + "%"
            + " | Analista: " + getanalista() + " (" + getdataInicio() + " a " + getdataFim() + ")";
    }
}
