package com.folium.util;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

// Guarda e lê listas de objetos em um arquivo.
// Os objetos precisam ser "Serializable" (Amostra, Analise e Usuario já são).
public class ArmazenamentoArquivo {

    public static <T> void salvarLista(String caminho, List<T> lista) {
        try {
            Path arquivo = Paths.get(caminho);
            // Cria a pasta (ex.: "dados") se ela ainda não existir
            if (arquivo.getParent() != null) {
                Files.createDirectories(arquivo.getParent());
            }
            try (ObjectOutputStream saida = new ObjectOutputStream(new FileOutputStream(caminho))) {
                saida.writeObject(new ArrayList<>(lista));
            }
        } catch (IOException e) {
            throw new IllegalStateException("Erro ao salvar o arquivo " + caminho + ": " + e.getMessage(), e);
        }
    }

    // Se o arquivo ainda não existe (primeira vez que o sistema roda), devolve uma lista vazia
    @SuppressWarnings("unchecked")
    public static <T> List<T> carregarLista(String caminho) {
        File arquivo = new File(caminho);
        if (!arquivo.exists()) {
            return new ArrayList<>();
        }
        try (ObjectInputStream entrada = new ObjectInputStream(new FileInputStream(arquivo))) {
            return (List<T>) entrada.readObject();
        } catch (IOException | ClassNotFoundException e) {
            throw new IllegalStateException("Erro ao ler o arquivo " + caminho + ": " + e.getMessage(), e);
        }
    }
}
