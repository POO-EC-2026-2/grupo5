package com.folium.model;

public class AmostraSolo extends Amostra {
    private static final long serialVersionUID = 1L;

    private double profundidadeCm;
    private String tipoSolo;
    private double umidadePercentual;

    public AmostraSolo(
        int codigoAmostra,
        String tipoDiagnostico,
        String municipioColeta,
        String responsavelColeta,
        String coordenadasColeta,
        String destinacaoFinal,
        double profundidadeCm,
        String tipoSolo,
        double umidadePercentual
    ) {
        super(codigoAmostra, tipoDiagnostico, municipioColeta, responsavelColeta, coordenadasColeta, destinacaoFinal);
        setProfundidadeCm(profundidadeCm);
        setTipoSolo(tipoSolo);
        setUmidadePercentual(umidadePercentual);
    }

    public double getProfundidadeCm() {
        return profundidadeCm;
    }

    public void setProfundidadeCm(double profundidadeCm) {
        if (profundidadeCm < 0) {
            throw new IllegalArgumentException("Profundidade não pode ser negativa");
        }
        this.profundidadeCm = profundidadeCm;
    }

    public String getTipoSolo() {
        return tipoSolo;
    }

    public void setTipoSolo(String tipoSolo) {
        if (tipoSolo == null || tipoSolo.isBlank()) {
            throw new IllegalArgumentException("Tipo de solo é obrigatório");
        }
        this.tipoSolo = tipoSolo;
    }

    public double getUmidadePercentual() {
        return umidadePercentual;
    }

    public void setUmidadePercentual(double umidadePercentual) {
        if (umidadePercentual < 0 || umidadePercentual > 100) {
            throw new IllegalArgumentException("Umidade deve estar entre 0% e 100%");
        }
        this.umidadePercentual = umidadePercentual;
    }

    @Override
    public String getDetalhesEspecificos() {
        return "Tipo: Solo | Profundidade: " + profundidadeCm + " cm | Solo: " + tipoSolo + " | Umidade: " + umidadePercentual + "%";
    }
}
