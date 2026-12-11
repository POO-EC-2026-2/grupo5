package com.folium.model;
 
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
 
public class ProcessamentoTeste {
 
    private Amostra amostra;
    private Processamento processamento;

    //Criação de um exemplo de teste
    //Instanciei um objeto usando a Classe AmostraFolha pois a Classe Amostra é abstrata
    @BeforeEach
    void setUp() {
        amostra = new AmostraFolha(1, "Nutricional", "Goiânia", "Carlos", "-16.68,-49.25", "Descarte", 40, "Maduro");
        processamento = new Processamento("01/03", "02/03", "Maria", amostra, "Secagem", 60.0);
    }

    //Teste 01 - Verificação se os getters de método e de temperatura funcionam adequadamente
    @Test
    void pr01_gettersDevemRetornarMetodoETemperaturaDoConstrutor() {
        assertEquals("Secagem", processamento.getMetodo());
        assertEquals(60.0, processamento.getTemperatura(), 0.001);
    }

    //Teste 02 - Verificação se o resumo do processamento mostra amostra, método, temperatura, analista e datas
    @Test
    void pr02_resumoDeveMostrarDadosDoProcessamento() {
        String resumo = processamento.getResumo();
        assertTrue(resumo.contains("Amostra #1"));
        assertTrue(resumo.contains("Método: Secagem"));
        assertTrue(resumo.contains("Temp: 60.0"));
        assertTrue(resumo.contains("Analista: Maria"));
        assertTrue(resumo.contains("01/03 a 02/03"));
    }

    //Teste 03 - Verificação se o relatório da amostra inclui o resumo do processamento registrado
    @Test
    void pr03_relatorioDaAmostraDeveIncluirResumoDoProcessamento() {
        amostra.receber("Maria");
        amostra.registrarProcessamento(processamento);
        assertTrue(amostra.gerarRelatorio().contains(processamento.getResumo()));
    }

    //Teste 04 - Verificação se método de processamento vazio é recusado
    @Test
    void pr04_metodoVazioDeveSerRecusado() {
        assertThrows(Exception.class, () -> new Processamento("01/03", "02/03", "Maria", amostra, "", 60.0));
    }

    //Teste 05 - Verificação se temperatura abaixo do zero absoluto (-273,15 °C) é recusada
    @Test
    void pr05_temperaturaAbaixoDoZeroAbsolutoDeveSerRecusada() {
        assertThrows(Exception.class, () -> new Processamento("01/03", "02/03", "Maria", amostra, "Secagem", -300.0));
    }
}
