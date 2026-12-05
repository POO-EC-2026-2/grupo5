public class AmostraSolo extends Amostra {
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
        this.profundidadeCm = profundidadeCm;
        this.tipoSolo = tipoSolo;
        this.umidadePercentual = umidadePercentual;
    }

    public double getProfundidadeCm() {
        return profundidadeCm;
    }

    public String getTipoSolo() {
        return tipoSolo;
    }

    public double getUmidadePercentual() {
        return umidadePercentual;
    }

    @Override
    public String getDetalhesEspecificos() {
        return "Tipo: Solo | Profundidade: " + profundidadeCm + " cm | Solo: " + tipoSolo + " | Umidade: " + umidadePercentual + "%";
    }
}
