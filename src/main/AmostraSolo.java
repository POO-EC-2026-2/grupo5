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

        // Correção do teste t04: profundidade não pode ser negativa
        if (profundidadeCm < 0) {
            throw new IllegalArgumentException("Profundidade não pode ser negativa");
        }
 
        // Correção dos testes t06 e t07: umidade deve estar entre 0% e 100%
        if (umidadePercentual < 0 || umidadePercentual > 100) {
            throw new IllegalArgumentException("Umidade deve estar entre 0% e 100%");
        }
        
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
