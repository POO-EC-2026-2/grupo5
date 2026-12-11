package com.folium.model;

public class AmostraFolha extends Amostra {
    private static final long serialVersionUID = 1L;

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

        // Novo - o construtor agora usa os setters, assim a validação fica em um lugar só
        setAreaFoliarCm2(areaFoliarCm2);
        setEstagioMaturacao(estagioMaturacao);
    }

    public double getAreaFoliarCm2() {
        return areaFoliarCm2;
    }

    // Correção dos testes t05 e t07: área foliar deve ser maior que 0
    public void setAreaFoliarCm2(double areaFoliarCm2) {
        if (areaFoliarCm2 <= 0) {
            throw new IllegalArgumentException("Área foliar deve ser maior que 0");
        }
        this.areaFoliarCm2 = areaFoliarCm2;
    }

    public String getEstagioMaturacao() {
        return estagioMaturacao;
    }

    // Correção dos testes t04 e t08: estágio de maturação não pode ser nulo nem vazio
    public void setEstagioMaturacao(String estagioMaturacao) {
        if (estagioMaturacao == null || estagioMaturacao.isBlank()) {
            throw new IllegalArgumentException("Estágio de maturação é obrigatório");
        }
        this.estagioMaturacao = estagioMaturacao;
    }

    @Override
    public String getDetalhesEspecificos() {
        return "Tipo: Folha | Área foliar: " + areaFoliarCm2 + " cm² | Maturação: " + estagioMaturacao;
    }
}
