package com.folium.repository;

import com.folium.model.Perfil;
import com.folium.model.Usuario;
import com.folium.util.ArmazenamentoArquivo;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class UsuarioRepository {

    private final List<Usuario> usuarios;
    private final String caminhoArquivo;

    public UsuarioRepository() {
        this("dados/usuarios.dat");
    }

    public UsuarioRepository(String caminhoArquivo) {
        this.caminhoArquivo = caminhoArquivo;
        this.usuarios = ArmazenamentoArquivo.carregarLista(caminhoArquivo);
    }

    public void salvar(Usuario usuario) {
        if (usuario == null) {
            throw new IllegalArgumentException("O usuário não pode ser nulo.");
        }
        if (buscarPorLogin(usuario.getLogin()).isPresent()) {
            throw new IllegalArgumentException("Já existe um usuário com o login " + usuario.getLogin());
        }
        usuarios.add(usuario);
        gravarNoArquivo();
    }

    public Optional<Usuario> buscarPorLogin(String login) {
        if (login == null) {
            return Optional.empty();
        }
        String loginBuscado = login.trim().toLowerCase();
        for (Usuario u : usuarios) {
            if (u.getLogin().equals(loginBuscado)) {
                return Optional.of(u);
            }
        }
        return Optional.empty();
    }

    public List<Usuario> listarTodos() {
        return new ArrayList<>(usuarios);
    }

    public Optional<Usuario> autenticar(String login, String senha) {
        Optional<Usuario> encontrado = buscarPorLogin(login);
        if (encontrado.isPresent() && encontrado.get().senhaConfere(senha)) {
            return encontrado;
        }
        return Optional.empty();
    }

    public void atualizar(Usuario usuario) {
        if (usuario == null) {
            throw new IllegalArgumentException("O usuário não pode ser nulo.");
        }
        for (int i = 0; i < usuarios.size(); i++) {
            if (usuarios.get(i).getLogin().equals(usuario.getLogin())) {
                usuarios.set(i, usuario);
                gravarNoArquivo();
                return;
            }
        }
        throw new IllegalArgumentException("Não existe usuário com o login " + usuario.getLogin());
    }

    public boolean remover(String login) {
        Optional<Usuario> encontrado = buscarPorLogin(login);
        if (encontrado.isPresent()) {
            usuarios.remove(encontrado.get());
            gravarNoArquivo();
            return true;
        }
        return false;
    }

    public int quantidade() {
        return usuarios.size();
    }

    public void criarUsuariosPadraoSeVazio() {
        if (usuarios.isEmpty()) {
            salvar(new Usuario("Coletor Padrão", "coletor", "1234", Perfil.COLETOR));
            salvar(new Usuario("Analista Padrão", "analista", "1234", Perfil.ANALISTA));
        }
    }

    private void gravarNoArquivo() {
        ArmazenamentoArquivo.salvarLista(caminhoArquivo, usuarios);
    }
}
