package com.folium.model;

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

    //Teste a01 - Verificação se os getters de datas e de analista herdados da classe Analise retornam os valores do construtor
    @Test
    void an01_gettersDaAnaliseDevemRetornarValoresDoConstrutor() {
        assertEquals("01/03", processamento.getdataInicio());
        assertEquals("02/03", processamento.getdataFim());
        assertEquals("Maria", processamento.getanalista());
    }

    //Teste a02 - Verificação se a análise guarda a mesma amostra que recebeu no construtor
    @Test
    void an02_getAmostraDeveRetornarAMesmaAmostraDoConstrutor() {
        assertSame(amostra, processamento.getAmostra());
        assertSame(amostra, extracao.getAmostra());
        assertSame(amostra, determinacao.getAmostra());
    }

    //Teste a03 - Verificação se analista vazio é recusado
    @Test
    void an03_analistaVazioDeveSerRecusado() {
        assertThrows(Exception.class, () -> new Processamento("01/03", "02/03", "", amostra, "Secagem", 60.0));
    }

    //Teste a04 - Verificação se analista nulo é recusado
    @Test
    void an04_analistaNuloDeveSerRecusado() {
        assertThrows(Exception.class, () -> new Processamento("01/03", "02/03", null, amostra, "Secagem", 60.0));
    }

    //Teste a05 - Verificação se amostra nula é recusada
    @Test
    void an05_amostraNulaDeveSerRecusada() {
        assertThrows(Exception.class, () -> new Processamento("01/03", "02/03", "Maria", null, "Secagem", 60.0));
    }

    //Teste a06 - Verificação se data de início vazia é recusada
    @Test
    void an06_dataInicioVaziaDeveSerRecusada() {
        assertThrows(Exception.class, () -> new Processamento("", "02/03", "Maria", amostra, "Secagem", 60.0));
    }

    //Teste a07 - Verificação se data de fim vazia é recusada
    @Test
    void an07_dataFimVaziaDeveSerRecusada() {
        assertThrows(Exception.class, () -> new Processamento("01/03", "", "Maria", amostra, "Secagem", 60.0));
    }
}
