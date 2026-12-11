package com.folium.model;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;

public class AmostraSoloTeste {

    private AmostraSolo solo;

    @BeforeEach
    void setUp (){
        solo = new AmostraSolo(7, "Nutricional", "Goiânia", "João","-16.68,-49.25", "Descarte", 20, "Argiloso", 15.5);
    }

    //Teste 01 - Verifica se os getters dos atributos profundidade, tipoSolo e umidade estão funcionando corretamente
    @Test
    void as01_gettersDevemRetornarOsValoresDoConstrutor() {
        assertEquals(20.0, solo.getProfundidadeCm(), 0.001);
        assertEquals("Argiloso", solo.getTipoSolo());
        assertEquals(15.5, solo.getUmidadePercentual(), 0.001);
    }

    //Teste 02 - Confere se os getters herdados da classe mãe estão funcionando
    @Test
    void as02_gettersHerdadosDaAmostraDevemFuncionarNoSolo() {
        assertEquals(7, solo.getCodigoAmostra());
        assertEquals("Goiânia", solo.getMunicipioColeta());
        assertEquals("Coletada e Enviada", solo.getStatus());
    }

    //Teste 03 - Verifica se os dados específicos são exibidos corretamente
    @Test
    void as03_detalhesEspecificosDevemMostrarDadosDoSolo() {
        String detalhes = solo.getDetalhesEspecificos();
        assertTrue(detalhes.contains("Tipo: Solo"));
        assertTrue(detalhes.contains("20.0"));
        assertTrue(detalhes.contains("Argiloso"));
        assertTrue(detalhes.contains("15.5"));
    }

    //Teste 04 - Testa se valores abaixo de zero para profundidade são recusados
    @Test
    void as04_profundidadeNegativaDeveSerRecusada() {
        assertThrows(Exception.class, () -> new AmostraSolo(1, "Nutricional", "Goiânia", "João", "-16.68,-49.25", "Descarte", -10.0, "Argiloso", 50.0));
    }

    //Teste 05 - Verificação se a classe AmostraSolo herdou corretamente o fluxo da classe mãe Amostra
    @Test
    void as05_soloDeveSeguirOFluxoHerdadoDaAmostra() {
        solo.receber("Maria");
        solo.registrarDescarte("Incineração");
        assertEquals("Descartada", solo.getStatus());
    }

    //Teste 06 - Testa se valores abaixo de 0% de umidade são recusados
    @Test
    void as06_umidadeNegativaDeveSerRecusada() {
        assertThrows(Exception.class, () -> new AmostraSolo(1, "Nutricional", "Goiânia", "João", "-16.68,-49.25", "Descarte", 20.0, "Argiloso", -10.0));
    }

    //Teste 07 - Testa se valores acima de 100% de umidade são recusados
    @Test
    void as07_umidadeAcimaDeCemDeveSerRecusada() {
        assertThrows(Exception.class, () -> new AmostraSolo(1, "Nutricional", "Goiânia", "João", "-16.68,-49.25", "Descarte", 20.0, "Argiloso", 150.0));
    }

    //Teste 08 - Checa se o relatório geral inclui as informações específicas do solo
    @Test
    void as08_relatorioDeveIncluirOsDetalhesDoSolo() {
        assertTrue(solo.gerarRelatorio().contains("Tipo: Solo"));
    }
}
