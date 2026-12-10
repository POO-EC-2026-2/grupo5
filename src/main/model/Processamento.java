package com.folium.model;

public class Processamento extends Analise {
    private static final long serialVersionUID = 1L;

    private String metodo;
    private double temperatura;

    public Processamento(String dataInicio, String dataFim, String analista, Amostra amostra, String metodo, double temperatura) {
        super(dataInicio, dataFim, analista, amostra);
        this.metodo = metodo;
        this.temperatura = temperatura;
    }

    public String getMetodo() { return metodo; }
    public double getTemperatura() { return temperatura; }

    @Override
    public String getResumo() {
        return "Amostra #" + getAmostra().getCodigoAmostra()
            + " | Método: " + metodo + " | Temp: " + temperatura + "°C"
            + " | Analista: " + getanalista() + " (" + getdataInicio() + " a " + getdataFim() + ")";
    }
}
