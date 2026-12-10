package com.folium.model;

public class Determinacao extends Analise {
    private static final long serialVersionUID = 1L;

    private String compostoAlvo;
    private String resultado;

    public Determinacao(String dataInicio, String dataFim, String analista, Amostra amostra, String compostoAlvo, String resultado) {
        super(dataInicio, dataFim, analista, amostra);
        validarTexto(compostoAlvo, "Composto alvo");
        validarTexto(resultado, "Resultado");
        this.compostoAlvo = compostoAlvo;
        this.resultado = resultado;
    }

    public String getCompostoAlvo() { return compostoAlvo; }
    public String getResultado() { return resultado; }

    @Override
    public String getResumo() {
        return "Amostra #" + getAmostra().getCodigoAmostra()
            + " | Composto: " + compostoAlvo + " | Resultado: " + resultado
            + " | Analista: " + getanalista() + " (" + getdataInicio() + " a " + getdataFim() + ")";
    }
}
