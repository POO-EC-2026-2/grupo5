import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;

public class AnaliseTeste {

    private Amostra amostra;
    private Processamento processamento;
    private Extracao extracao;
    private Determinacao determinacao;

    //Criação de um exemplo de teste
    //Instanciei um objeto usando a Classe AmostraFolha pois a Classe Amostra é abstrata
    @BeforeEach
    void setUp() {
        amostra = new AmostraFolha(1, "Nutricional", "Goiânia", "Carlos", "-16.68,-49.25", "Descarte", 40, "Maduro");
        processamento = new Processamento("01/03", "02/03", "Maria", amostra, "Secagem", 60.0);
        extracao = new Extracao("03/03", "04/03", "Maria", amostra, "Etanol", 12.5);
        determinacao = new Determinacao("05/03", "06/03", "Maria", amostra, "Flavonoides", "Positivo");
    }

    //Testes da Classe Analise (Classe mãe)

    //Teste t01 - Verificação se os getters de datas e de analista herdados da classe Analise retornam os valores do construtor
    @Test
    void t01_gettersDaAnaliseDevemRetornarValoresDoConstrutor() {
        assertEquals("01/03", processamento.getdataInicio());
        assertEquals("02/03", processamento.getdataFim());
        assertEquals("Maria", processamento.getanalista());
    }

    //Teste t02 - Verificação se a análise guarda a mesma amostra que recebeu no construtor
    @Test
    void t02_getAmostraDeveRetornarAMesmaAmostraDoConstrutor() {
        assertSame(amostra, processamento.getAmostra());
        assertSame(amostra, extracao.getAmostra());
        assertSame(amostra, determinacao.getAmostra());
    }

    //Teste t03 - Verificação se analista vazio é recusado
    @Test
    void t03_analistaVazioDeveSerRecusado() {
        assertThrows(Exception.class, () -> new Processamento("01/03", "02/03", "", amostra, "Secagem", 60.0));
    }

    //Teste t04 - Verificação se analista nulo é recusado
    @Test
    void t04_analistaNuloDeveSerRecusado() {
        assertThrows(Exception.class, () -> new Processamento("01/03", "02/03", null, amostra, "Secagem", 60.0));
    }

    //Teste t05 - Verificação se amostra nula é recusada
    @Test
    void t05_amostraNulaDeveSerRecusada() {
        assertThrows(Exception.class, () -> new Processamento("01/03", "02/03", "Maria", null, "Secagem", 60.0));
    }

    //Teste t06 - Verificação se data de início vazia é recusada
    @Test
    void t06_dataInicioVaziaDeveSerRecusada() {
        assertThrows(Exception.class, () -> new Processamento("", "02/03", "Maria", amostra, "Secagem", 60.0));
    }

    //Teste t07 - Verificação se data de fim vazia é recusada
    @Test
    void t07_dataFimVaziaDeveSerRecusada() {
        assertThrows(Exception.class, () -> new Processamento("01/03", "", "Maria", amostra, "Secagem", 60.0));
    }

    // Testes Classe Processamento

    //Teste p01 - Verificação se os getters de método e de temperatura funcionam adequadamente
    @Test
    void p01_gettersDevemRetornarMetodoETemperaturaDoConstrutor() {
        assertEquals("Secagem", processamento.getMetodo());
        assertEquals(60.0, processamento.getTemperatura(), 0.001);
    }

    //Teste p02 - Verificação se o resumo do processamento mostra amostra, método, temperatura, analista e datas
    @Test
    void p02_resumoDeveMostrarDadosDoProcessamento() {
        String resumo = processamento.getResumo();
        assertTrue(resumo.contains("Amostra #1"));
        assertTrue(resumo.contains("Método: Secagem"));
        assertTrue(resumo.contains("Temp: 60.0"));
        assertTrue(resumo.contains("Analista: Maria"));
        assertTrue(resumo.contains("01/03 a 02/03"));
    }

    //Teste p03 - Verificação se o relatório da amostra inclui o resumo do processamento registrado
    @Test
    void p03_relatorioDaAmostraDeveIncluirResumoDoProcessamento() {
        amostra.receber("Maria");
        amostra.registrarProcessamento(processamento);
        assertTrue(amostra.gerarRelatorio().contains(processamento.getResumo()));
    }

    //Teste p04 - Verificação se método de processamento vazio é recusado
    @Test
    void p04_metodoVazioDeveSerRecusado() {
        assertThrows(Exception.class, () -> new Processamento("01/03", "02/03", "Maria", amostra, "", 60.0));
    }

    //Teste p05 - Verificação se temperatura abaixo do zero absoluto (-273,15 °C) é recusada
    @Test
    void p05_temperaturaAbaixoDoZeroAbsolutoDeveSerRecusada() {
        assertThrows(Exception.class, () -> new Processamento("01/03", "02/03", "Maria", amostra, "Secagem", -300.0));
    }

    // Testes Classe Extracao

    //Teste e01 - Verificação se os getters de solvente e de rendimento funcionam adequadamente
    @Test
    void e01_gettersDevemRetornarSolventeERendimentoDoConstrutor() {
        assertEquals("Etanol", extracao.getSolvente());
        assertEquals(12.5, extracao.getRendimentoPercentual(), 0.001);
    }

    //Teste e02 - Verificação se o resumo da extração mostra amostra, solvente, rendimento, analista e datas
    @Test
    void e02_resumoDeveMostrarDadosDaExtracao() {
        String resumo = extracao.getResumo();
        assertTrue(resumo.contains("Amostra #1"));
        assertTrue(resumo.contains("Solvente: Etanol"));
        assertTrue(resumo.contains("Rendimento: 12.5%"));
        assertTrue(resumo.contains("Analista: Maria"));
        assertTrue(resumo.contains("03/03 a 04/03"));
    }

    //Teste e03 - Verificação se solvente vazio é recusado
    @Test
    void e03_solventeVazioDeveSerRecusado() {
        assertThrows(Exception.class, () -> new Extracao("03/03", "04/03", "Maria", amostra, "", 12.5));
    }

    //Teste e04 - Verificação se rendimento abaixo de 0% é recusado
    @Test
    void e04_rendimentoNegativoDeveSerRecusado() {
        assertThrows(Exception.class, () -> new Extracao("03/03", "04/03", "Maria", amostra, "Etanol", -5.0));
    }

    //Teste e05 - Verificação se rendimento acima de 100% é recusado
    @Test
    void e05_rendimentoAcimaDeCemDeveSerRecusado() {
        assertThrows(Exception.class, () -> new Extracao("03/03", "04/03", "Maria", amostra, "Etanol", 150.0));
    }

    // Testes Classe Determinacao

    //Teste d01 - Verificação se os getters de composto alvo e de resultado funcionam adequadamente
    @Test
    void d01_gettersDevemRetornarCompostoEResultadoDoConstrutor() {
        assertEquals("Flavonoides", determinacao.getCompostoAlvo());
        assertEquals("Positivo", determinacao.getResultado());
    }

    //Teste d02 - Verificação se o resumo da determinação mostra amostra, composto, resultado, analista e datas
    @Test
    void d02_resumoDeveMostrarDadosDaDeterminacao() {
        String resumo = determinacao.getResumo();
        assertTrue(resumo.contains("Amostra #1"));
        assertTrue(resumo.contains("Composto: Flavonoides"));
        assertTrue(resumo.contains("Resultado: Positivo"));
        assertTrue(resumo.contains("Analista: Maria"));
        assertTrue(resumo.contains("05/03 a 06/03"));
    }

    //Teste d03 - Verificação se composto alvo vazio é recusado
    @Test
    void d03_compostoAlvoVazioDeveSerRecusado() {
        assertThrows(Exception.class, () -> new Determinacao("05/03", "06/03", "Maria", amostra, "", "Positivo"));
    }

    //Teste d04 - Verificação se resultado vazio é recusado
    @Test
    void d04_resultadoVazioDeveSerRecusado() {
        assertThrows(Exception.class, () -> new Determinacao("05/03", "06/03", "Maria", amostra, "Flavonoides", ""));
    }
}
