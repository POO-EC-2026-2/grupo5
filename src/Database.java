import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;

public class Database {
    private List<Amostra> amostras = new ArrayList<>();
    private List<Analise> analises = new ArrayList<>();

    public void salvarAmostra(Amostra amostra) {
        if (buscarAmostraPorCodigo(amostra.getCodigoAmostra()) != null) {
            System.out.println("Erro: Já existe uma amostra com o código " + amostra.getCodigoAmostra());
            return;
        }
        amostras.add(amostra);
    }

    public Amostra buscarAmostraPorCodigo(int codigoAmostra) {
        for (Amostra a : amostras) {
            if (a.getCodigoAmostra() == codigoAmostra) {
                return a;
            }
        }
        return null;
    }

    public List<Amostra> listarAmostras() {
        return amostras;
    }

    public boolean removerAmostra(int codigoAmostra) {
        Amostra encontrada = buscarAmostraPorCodigo(codigoAmostra);
        if (encontrada != null) {
            amostras.remove(encontrada);
            return true;
        }
        return false;
    }

    public void salvarAnalise(Analise analise) {
        analises.add(analise);
    }

    public List<Analise> listarAnalisesPorAmostra(int codigoAmostra) {
        List<Analise> resultado = new ArrayList<>();
        for (Analise an : analises) {
            if (an.getAmostra().getCodigoAmostra() == codigoAmostra) {
                resultado.add(an);
            }
        }
        return resultado;
    }

    public void exportarRelatoriosTxt(String nomeArquivo) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(nomeArquivo))) {
            for (Amostra a : amostras) {
                writer.println(a.gerarRelatorio());
                writer.println("----------------------------------------");
            }
            System.out.println("Relatórios salvos em " + nomeArquivo);
        } catch (IOException e) {
            System.out.println("Erro ao salvar arquivo: " + e.getMessage());
        }
    }
}
