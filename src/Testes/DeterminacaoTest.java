package com.folium.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;

public class DeterminacaoTest {

    private Amostra amostra;
    private Determinacao determinacao;

    //Criação de um exemplo de teste
    //Instanciei um objeto usando a Classe AmostraFolha pois a Classe Amostra é abstrata
    @BeforeEach
    void setUp() {
        amostra = new AmostraFolha(1, "Nutricional", "Goiânia", "Carlos", "-16.68,-49.25", "Descarte", 40, "Maduro");
        determinacao = new Determinacao("05/03", "06/03", "Maria", amostra, "Flavonoides", "Positivo");
    }

    //Teste d01 - Verificação se os getters de composto alvo e de resultado funcionam adequadamente
    @Test
    void de01_gettersDevemRetornarCompostoEResultadoDoConstrutor() {
        assertEquals("Flavonoides", determinacao.getCompostoAlvo());
        assertEquals("Positivo", determinacao.getResultado());
    }

    //Teste d02 - Verificação se o resumo da determinação mostra amostra, composto, resultado, analista e datas
    @Test
    void de02_resumoDeveMostrarDadosDaDeterminacao() {
        String resumo = determinacao.getResumo();
        assertTrue(resumo.contains("Amostra #1"));
        assertTrue(resumo.contains("Composto: Flavonoides"));
        assertTrue(resumo.contains("Resultado: Positivo"));
        assertTrue(resumo.contains("Analista: Maria"));
        assertTrue(resumo.contains("05/03 a 06/03"));
    }

    //Teste d03 - Verificação se composto alvo vazio é recusado
    @Test
    void de03_compostoAlvoVazioDeveSerRecusado() {
        assertThrows(Exception.class, () -> new Determinacao("05/03", "06/03", "Maria", amostra, "", "Positivo"));
    }

    //Teste d04 - Verificação se resultado vazio é recusado
    @Test
    void de04_resultadoVazioDeveSerRecusado() {
        assertThrows(Exception.class, () -> new Determinacao("05/03", "06/03", "Maria", amostra, "Flavonoides", ""));
    }
}
