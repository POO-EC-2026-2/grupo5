package com.folium.model;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;

public class AmostraTeste {

    private Amostra amostra;

    //Criação de um exemplo de teste
    @BeforeEach
    void setUp() {
        amostra = new AmostraFolha (1, "Nutricional", "Goiânia", "Carlos", "-16.68,-49.25", "Descarte", 40, "Maduro");
    }

    //Teste 01 - Verificar se receber a amostra com analista vazio é recusado
    @Test
    void am01_receberComAnalistaVazioDeveSerRecusado() {
        assertThrows(Exception.class, () -> amostra.receber(""));
    }

    //Teste 02 - Checar se cada amostra criada recebe o status de "Coletada e Enviada"
    @Test
    void am02_amostraNovaComecaComoColetadaEEnviada() {
        assertEquals("Coletada e Enviada", amostra.getStatus());
    }

    //Teste 03 - Checagem de mudança de status de "Coletada e Enviada" para "Recebida"
    @Test
    void am03_receberMudaStatusParaRecebida() {
        amostra.receber("Maria");
        assertEquals("Recebida", amostra.getStatus());
    }

    //Teste 04 - Checagem de mudança de status de "Recebida" para "Processada"
    @Test
    void am04_processamentoMudaStatusParaProcessada() {
        amostra.receber("Maria");
        amostra.registrarProcessamento(new Processamento("01/03", "02/03", "Maria", amostra, "Secagem", 60.0));
        assertEquals("Processada", amostra.getStatus());
    }

    //Teste 05 - Demonstração do fluxo completo
    @Test
    void am05_fluxoCompletoTerminaEmDeterminacaoConcluida() {
        amostra.receber("Maria");
        amostra.registrarProcessamento(new Processamento("01/03", "02/03", "Maria", amostra, "Secagem", 60.0));

        amostra.registrarExtracao(new Extracao("03/03", "04/03", "Maria", amostra, "Etanol", 12.5));

        amostra.registrarDeterminacao(new Determinacao("05/03", "06/03", "Maria", amostra, "Flavonoides", "Positivo"));

        assertEquals("Determinação Concluída", amostra.getStatus());
    }

    //Teste 06 - Extração sem o status de processamento é recusada
    @Test
    void am06_extracaoSemProcessamentoDeveSerRecusada() {
        amostra.receber("Maria");
        assertThrows(Exception.class, () ->amostra.registrarExtracao(new Extracao("03/03", "04/03", "Maria", amostra, "Etanol", 12.5)));
    }
    
    //Teste 07 - Verificação de mudança de status para "Descartada"
    @Test
    void am07_descarteMudaStatusParaDescartada() {
        amostra.receber("Maria");
        amostra.registrarDescarte("Incineração");
        assertEquals("Descartada", amostra.getStatus());
    }

    //Teste 08 - Verificação se código negativo ou igual a 0 é recusado
    @Test
    void am08_codigoNegativoOuZeroDeveSerRecusado() {
        assertThrows(Exception.class, () -> new AmostraFolha(-5, "Nutricional", "Goiânia", "João", "-16.68,-49.25", "Descarte", 30.0, "Maduro"));

        assertThrows(Exception.class, () -> new AmostraFolha(0, "Nutricional", "Goiânia", "João", "-16.68,-49.25", "Descarte", 30.0, "Maduro"));
    }

    //Teste 09 - Verificar se o relatório de uma amostra nova mostra Processamento como pendente
    @Test
    void am09_relatorioDeAmostraNovaMostraProcessamentoPendente() {
        assertTrue(amostra.gerarRelatorio().contains("Processamento: Pendente"));
    }
}
