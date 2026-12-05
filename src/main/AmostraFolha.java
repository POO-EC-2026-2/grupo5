public class AmostraFolha extends Amostra {
    private double areaFoliarCm2;
    private String estagioMaturacao;

    public AmostraFolha(
        int codigoAmostra,
        String tipoDiagnostico,
        String municipioColeta,
        String responsavelColeta,
        String coordenadasColeta,
        String destinacaoFinal,
        double areaFoliarCm2,
        String estagioMaturacao
    ) {
        super(codigoAmostra, tipoDiagnostico, municipioColeta, responsavelColeta, coordenadasColeta, destinacaoFinal);
        this.areaFoliarCm2 = areaFoliarCm2;
        this.estagioMaturacao = estagioMaturacao;
    }

    public double getAreaFoliarCm2() {
        return areaFoliarCm2;
    }

    public String getEstagioMaturacao() {
        return estagioMaturacao;
    }

    @Override
    public String getDetalhesEspecificos() {
        return "Tipo: Folha | Área foliar: " + areaFoliarCm2 + " cm² | Maturação: " + estagioMaturacao;
    }
}
