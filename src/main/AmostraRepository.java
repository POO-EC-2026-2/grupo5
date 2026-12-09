package com.folium.repository;

import com.folium.model.Amostra;
import com.folium.model.Analise;
import com.folium.util.ArmazenamentoArquivo;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

// Novo - Este repositório agora também substitui a antiga classe Database.
// Toda alteração (salvar, atualizar, remover) é gravada no arquivo na hora.
public class AmostraRepository {

    private final List<Amostra> amostras;
    private final String caminhoArquivo;

    // Construtor normal: usa o arquivo padrão
    public AmostraRepository() {
        this("dados/amostras.dat");
    }

    // Construtor com arquivo escolhido (usado nos testes)
    public AmostraRepository(String caminhoArquivo) {
        this.caminhoArquivo = caminhoArquivo;
        this.amostras = ArmazenamentoArquivo.carregarLista(caminhoArquivo);
    }

    // CREATE - salvar amostra nova
    public void salvar(Amostra amostra) {
        if (amostra == null) {
            throw new IllegalArgumentException("A amostra não pode ser nula.");
        }
        if (buscarPorCodigo(amostra.getCodigoAmostra()).isPresent()) {
            throw new IllegalArgumentException(
                "Já existe uma amostra com o código " + amostra.getCodigoAmostra());
        }
        amostras.add(amostra);
        gravarNoArquivo();
    }

    // READ - busca pelo código; se não achar, devolve Optional vazio
    public Optional<Amostra> buscarPorCodigo(int codigo) {
        for (Amostra a : amostras) {
            if (a.getCodigoAmostra() == codigo) {
                return Optional.of(a);
            }
        }
        return Optional.empty();
    }

    // READ - devolve todas as amostras (uma cópia, para proteger a lista interna).
    public List<Amostra> listarTodas() {
        return new ArrayList<>(amostras);
    }

    // READ - lista de amostras de um município
    public List<Amostra> listarPorMunicipio(String municipio) {
        List<Amostra> resultado = new ArrayList<>();
        if (municipio == null) {
            return resultado;
        }
        for (Amostra a : amostras) {
            // municipio.equalsIgnoreCase(...) evita erro se o município da amostra for nulo
            if (municipio.equalsIgnoreCase(a.getMunicipioColeta())) {
                resultado.add(a);
            }
        }
        return resultado;
    }

    // READ - junta o processamento, a extração e a determinação que a amostra já tem
    // (no lugar do antigo listarAnalisesPorAmostra da classe Database)
    public List<Analise> listarAnalisesPorAmostra(int codigo) {
        List<Analise> resultado = new ArrayList<>();
        Optional<Amostra> encontrada = buscarPorCodigo(codigo);
        if (encontrada.isPresent()) {
            Amostra a = encontrada.get();
            if (a.getProcessamento() != null) {
                resultado.add(a.getProcessamento());
            }
            if (a.getExtracao() != null) {
                resultado.add(a.getExtracao());
            }
            if (a.getDeterminacao() != null) {
                resultado.add(a.getDeterminacao());
            }
        }
        return resultado;
    }

    // UPDATE - grava no arquivo as alterações feitas em uma amostra que já existe.
    // Como usar: busque a amostra, mude com os setters (ou com receber(),
    // registrarProcessamento() etc.) e depois chame atualizar(amostra).
    public void atualizar(Amostra amostra) {
        if (amostra == null) {
            throw new IllegalArgumentException("A amostra não pode ser nula.");
        }
        for (int i = 0; i < amostras.size(); i++) {
            if (amostras.get(i).getCodigoAmostra() == amostra.getCodigoAmostra()) {
                amostras.set(i, amostra);
                gravarNoArquivo();
                return;
            }
        }
        throw new IllegalArgumentException(
            "Não existe amostra com o código " + amostra.getCodigoAmostra());
    }

    // DELETE - remove amostra
    public boolean remover(int codigo) {
        boolean removeu = amostras.removeIf(a -> a.getCodigoAmostra() == codigo);
        if (removeu) {
            gravarNoArquivo();
        }
        return removeu;
    }

    public int quantidade() {
        return amostras.size();
    }

    // Veio da classe Database - gera um .txt com o relatório de todas as amostras
    public void exportarRelatoriosTxt(String nomeArquivo) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(nomeArquivo))) {
            for (Amostra a : amostras) {
                writer.println(a.gerarRelatorio());
                writer.println("----------------------------------------");
            }
        } catch (IOException e) {
            throw new IllegalStateException("Erro ao salvar arquivo: " + e.getMessage(), e);
        }
    }

    private void gravarNoArquivo() {
        ArmazenamentoArquivo.salvarLista(caminhoArquivo, amostras);
    }
}
