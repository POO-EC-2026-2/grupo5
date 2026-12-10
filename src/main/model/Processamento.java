package com.folium.model;

public class Processamento extends Analise {
    private static final long serialVersionUID = 1L;

    private String metodo;
    private double temperatura;

    public Processamento(String dataInicio, String dataFim, String analista, Amostra amostra, String metodo, double temperatura) {
        super(dataInicio, dataFim, analista, amostra);
        validarTexto(metodo, "Método de processamento");
        if (Double.isNaN(temperatura) || temperatura < -273.15) {
            throw new IllegalArgumentException("Temperatura não pode ser menor que -273,15 °C");
        }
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
