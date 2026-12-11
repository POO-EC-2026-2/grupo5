package com.folium.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;

public class ExtracaoTest {

    private Amostra amostra;
    private Extracao extracao;

    //Criação de um exemplo de teste
    //Instanciei um objeto usando a Classe AmostraFolha pois a Classe Amostra é abstrata
    @BeforeEach
    void setUp() {
        amostra = new AmostraFolha(1, "Nutricional", "Goiânia", "Carlos", "-16.68,-49.25", "Descarte", 40, "Maduro");
        extracao = new Extracao("03/03", "04/03", "Maria", amostra, "Etanol", 12.5);
    }

    //Teste e01 - Verificação se os getters de solvente e de rendimento funcionam adequadamente
    @Test
    void de01_gettersDevemRetornarSolventeERendimentoDoConstrutor() {
        assertEquals("Etanol", extracao.getSolvente());
        assertEquals(12.5, extracao.getRendimentoPercentual(), 0.001);
    }

    //Teste e02 - Verificação se o resumo da extração mostra amostra, solvente, rendimento, analista e datas
    @Test
    void de02_resumoDeveMostrarDadosDaExtracao() {
        String resumo = extracao.getResumo();
        assertTrue(resumo.contains("Amostra #1"));
        assertTrue(resumo.contains("Solvente: Etanol"));
        assertTrue(resumo.contains("Rendimento: 12.5%"));
        assertTrue(resumo.contains("Analista: Maria"));
        assertTrue(resumo.contains("03/03 a 04/03"));
    }

    //Teste e03 - Verificação se solvente vazio é recusado
    @Test
    void de03_solventeVazioDeveSerRecusado() {
        assertThrows(Exception.class, () -> new Extracao("03/03", "04/03", "Maria", amostra, "", 12.5));
    }

    //Teste e04 - Verificação se rendimento abaixo de 0% é recusado
    @Test
    void de04_rendimentoNegativoDeveSerRecusado() {
        assertThrows(Exception.class, () -> new Extracao("03/03", "04/03", "Maria", amostra, "Etanol", -5.0));
    }

    //Teste e05 - Verificação se rendimento acima de 100% é recusado
    @Test
    void de05_rendimentoAcimaDeCemDeveSerRecusado() {
        assertThrows(Exception.class, () -> new Extracao("03/03", "04/03", "Maria", amostra, "Etanol", 150.0));
    }
}
