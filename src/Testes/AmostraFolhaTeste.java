import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;

public class AmostraFolhaTeste {

    private AmostraFolha folha;

    @BeforeEach
    void setUp (){
        folha = new AmostraFolha(4, "Nutricional", "Goiânia", "Carlos", "-16.68,-49.25", "Coletada e Enviada", 40, "Maduro");
    }

    //Teste 01 - Verificação se os métodos get de área e de maturação estão funcionando adequadamente
    @Test
    void t01_gettersDevemRetornarAreaEMaturacaoDoConstrutor() {
        assertEquals(40, folha.getAreaFoliarCm2(), 0.001);
        assertEquals("Maduro", folha.getEstagioMaturacao());
    }

    //Teste 02 - Checagem dos getters da classe mãe que foram herdados
    @Test
    void t02_gettersHerdadosDaAmostraDevemFuncionarNaFolha() {
        assertEquals(4, folha.getCodigoAmostra());
        assertEquals("Goiânia", folha.getMunicipioColeta());
        assertEquals("Coletada e Enviada", folha.getStatus());
    }

    //Teste 03 - Funcionamento dos detalhes específicos da folha
    @Test
    void t03_detalhesEspecificosDevemMostrarDadosDaFolha() {
        String detalhes = folha.getDetalhesEspecificos();
        assertTrue(detalhes.contains("Tipo: Folha"));
        assertTrue(detalhes.contains("40"));
        assertTrue(detalhes.contains("Maduro"));
    }

    //Teste 04 - Validação se o estágio de maturação nulo é recusado
    @Test
    void t04_estagioDeMaturacaoNuloDeveSerRecusado() {
        assertThrows(Exception.class, () -> 
            new AmostraFolha(4, "Nutricional", "Goiânia", "Carlos", "-16.68,-49.25", "Coletada e Enviada", 40.0, null)
        );
    }

    //Teste 05 - Confere se o atributo de areaFoliar é recusado se o valor for 0
    @Test
    void t05_areaFoliarIgualAZeroDeveSerRecusada() {
        assertThrows(Exception.class, () -> 
        new AmostraFolha(4, "Nutricional", "Goiânia", "Carlos", "-16.68,-49.25", "Coletada e Enviada", 0.0, "Maduro"));

    }

    //Teste 06 - Verificação se a classe AmostraFolha herdou corretamente o fluxo da classe mãe Amostra
    @Test
    void t06_folhaDeveSeguirOFluxoHerdadoDaAmostra() {
        folha.receber("Maria");
        folha.registrarProcessamento(new Processamento("01/03", "02/03", "Maria", folha, "Secagem", 60.0));
        assertEquals("Processada", folha.getStatus());
    }

   //Teste 07 - Validação se o atributo de areaFoliar não permite valores negativos
    @Test
    void t07_areaFoliarNegativaDeveSerRecusada() {
        assertThrows(Exception.class, () -> new AmostraFolha(4, "Nutricional", "Goiânia", "Carlos", "-16.68,-49.25", "Coletada e Enviada", -40, "Maduro"));
    }

   //Teste 08 - Checa se estágio de maturação vazio é recusado
    @Test
    void t08_estagioDeMaturacaoVazioDeveSerRecusado() {
        assertThrows(Exception.class, () -> new AmostraFolha(4, "Nutricional", "Goiânia", "Carlos", "-16.68,-49.25", "Coletada e Enviada", 40, ""));
    }
}
