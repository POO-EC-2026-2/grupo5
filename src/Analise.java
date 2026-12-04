public abstract class Analise {
    private String dataInicio;
    private String dataFim;
    private String analista;
    private Amostra amostra;

    public Analise(String dataInicio, String dataFim, String analista, Amostra amostra) {
        this.dataInicio = dataInicio;
        this.dataFim = dataFim;
        this.analista = analista;
        this.amostra = amostra;
    }

    public abstract String getResumo();

    public String getdataInicio() {
        return dataInicio;
    }

    public String getdataFim() {
        return dataFim;
    }

    public String getanalista() {
        return analista;
    }

    public Amostra getAmostra() {
        return amostra;
    }
}

public class Processamento extends Analise {
    private String metodo;
    private double temperatura;

    public Processamento(String dataInicio, String dataFim, String analista, Amostra amostra, String metodo, double temperatura) {
        super(dataInicio, dataFim, analista, amostra);
        this.metodo = metodo;
        this.temperatura = temperatura;
    }

    public String getMetodo() {
        return metodo;
    }

    public double getTemperatura() {
        return temperatura;
    }

    @Override
    public String getResumo() {
        return "Amostra #" + getAmostra().getCodigoAmostra()
            + " | Método: " + metodo + " | Temp: " + temperatura + "°C"
            + " | Analista: " + getanalista() + " (" + getdataInicio() + " a " + getdataFim() + ")";
    }
}


public class Extracao extends Analise {
    private String solvente;
    private double rendimentoPercentual;

    public Extracao(String dataInicio, String dataFim, String analista, Amostra amostra, String solvente, double rendimentoPercentual) {
        super(dataInicio, dataFim, analista, amostra);
        this.solvente = solvente;
        this.rendimentoPercentual = rendimentoPercentual;
    }

    public String getSolvente() {
        return solvente;
    }

    public double getRendimentoPercentual() {
        return rendimentoPercentual;
    }

    @Override
    public String getResumo() {
        return "Amostra #" + getAmostra().getCodigoAmostra()
            + " | Solvente: " + solvente + " | Rendimento: " + rendimentoPercentual + "%"
            + " | Analista: " + getanalista() + " (" + getdataInicio() + " a " + getdataFim() + ")";
    }
}

public class Determinacao extends Analise {
    private String compostoAlvo;
    private String resultado;

    public Determinacao(String dataInicio, String dataFim, String analista, Amostra amostra, String compostoAlvo, String resultado) {
        super(dataInicio, dataFim, analista, amostra);
        this.compostoAlvo = compostoAlvo;
        this.resultado = resultado;
    }

    public String getCompostoAlvo() {
        return compostoAlvo;
    }

    public String getResultado() {
        return resultado;
    }

    @Override
    public String getResumo() {
        return "Amostra #" + getAmostra().getCodigoAmostra()
            + " | Composto: " + compostoAlvo + " | Resultado: " + resultado
            + " | Analista: " + getanalista() + " (" + getdataInicio() + " a " + getdataFim() + ")";
    }
}
