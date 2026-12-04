public abstract class Amostra {
    private int codigoAmostra;
    private String tipoDiagnostico;
    private String municipioColeta;
    private String responsavelColeta;
    private String coordenadasColeta;
    private String destinacaoFinal;

    private String status;
    private String analistaResponsavel;
    private String registroProcessamento;
    private String registroExtracao;
    private String registroDeterminacao;

    public Amostra(
        int codigoAmostra,
        String tipoDiagnostico,
        String municipioColeta,
        String responsavelColeta,
        String coordenadasColeta,
        String destinacaoFinal
    ) {
        setCodigoAmostra(codigoAmostra);
        this.tipoDiagnostico = tipoDiagnostico;
        this.municipioColeta = municipioColeta;
        this.responsavelColeta = responsavelColeta;
        this.coordenadasColeta = coordenadasColeta;
        this.destinacaoFinal = destinacaoFinal;
        this.status = "Coletada e Enviada";
    }

    // Receber amostras
    public void receber(String analistaResponsavel) {
        if (!"Coletada e Enviada".equals(this.status)) {
            System.out.println("Erro: A amostra não está disponível para recebimento.");
            return;
        }
        this.analistaResponsavel = analistaResponsavel;
        this.status = "Recebida";
    }

    //Registrar processamento
    public void registrarProcessamento(String detalhesProcessamento) {
        if (!"Recebida".equals(this.status)) {
            System.out.println("Erro: A amostra precisa ser recebida antes do processamento.");
            return;
        }
        this.registroProcessamento = detalhesProcessamento;
        this.status = "Processada";
    }

    //Registrar extração
    public void registrarExtracao(String detalhesExtracao) {
        if (!"Processada".equals(this.status)) {
            System.out.println("Erro: A amostra precisa ser processada antes da extração.");
            return;
        }
        this.registroExtracao = detalhesExtracao;
        this.status = "Extraída";
    }

    //Registrar determinação
    public void registrarDeterminacao(String resultadoDeterminacao) {
        if (!"Extraída".equals(this.status)) {
            System.out.println("Erro: A extração precisa ser feita antes da determinação.");
            return;
        }
        this.registroDeterminacao = resultadoDeterminacao;
        this.status = "Determinação Concluída";
    }

    //Registrar descarte
    public void registrarDescarte(String destinacaoFinal) {
        if ("Descartada".equals(this.status)) {
            System.out.println("Erro: A amostra já foi descartada.");
            return;
        }
        this.destinacaoFinal = destinacaoFinal;
        this.status = "Descartada";
    }

    //Visualizar relatórios
    public String gerarRelatorio() {
        return String.join(
            System.lineSeparator(),
            "=== Relatório da Amostra #" + codigoAmostra + " ===",
            "Status: " + status,
            "Diagnóstico: " + tipoDiagnostico,
            "Município: " + municipioColeta + " | Coordenadas: " + coordenadasColeta,
            "Coletor: " + responsavelColeta,
            "Analista: " + (analistaResponsavel != null ? analistaResponsavel : "Pendente"),
            "Processamento: " + (registroProcessamento != null ? registroProcessamento : "Pendente"),
            "Extração: " + (registroExtracao != null ? registroExtracao : "Pendente"),
            "Determinação: " + (registroDeterminacao != null ? registroDeterminacao : "Pendente"),
            "Destinação Final: " + destinacaoFinal,
            getDetalhesEspecificos()
        );
    }

    public abstract String getDetalhesEspecificos();

    // Getters e Setters
    public int getCodigoAmostra() {
        return codigoAmostra;
    }

    public void setCodigoAmostra(int codigoAmostra) {
        if (codigoAmostra > 0) {
            this.codigoAmostra = codigoAmostra;
        } else {
            System.out.println("Erro: Código inválido");
        }
    }

    public String getTipoDiagnostico() {
        return tipoDiagnostico;
    }

    public String getMunicipioColeta() {
        return municipioColeta;
    }

    public String getResponsavelColeta() {
        return responsavelColeta;
    }

    public String getCoordenadasColeta() {
        return coordenadasColeta;
    }

    public String getDestinacaoFinal() {
        return destinacaoFinal;
    }

    public String getStatus() {
        return status;
    }
}
