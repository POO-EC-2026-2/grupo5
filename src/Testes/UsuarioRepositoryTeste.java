package com.folium.repository;

import com.folium.model.Perfil;
import com.folium.model.Usuario;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

public class UsuarioRepositoryTeste {

    @TempDir
    Path pasta;

    private String caminho;
    private UsuarioRepository repositorio;

    @BeforeEach
    void setUp() {
        caminho = pasta.resolve("usuarios.dat").toString();
        repositorio = new UsuarioRepository(caminho);
    }

    //teste
    @Test
    void t01_salvarEBuscarPorLogin() {
        repositorio.salvar(new Usuario("Maria", "maria", "abcd", Perfil.ANALISTA));
        assertTrue(repositorio.buscarPorLogin("MARIA").isPresent());
    }

    @Test
    void t02_loginDuplicadoDeveSerRecusado() {
        repositorio.salvar(new Usuario("Maria", "maria", "abcd", Perfil.ANALISTA));
        assertThrows(Exception.class, () ->
            repositorio.salvar(new Usuario("Outra Maria", "Maria", "efgh", Perfil.COLETOR)));
    }

    @Test
    void t03_autenticarComDadosCorretosDeveFuncionar() {
        repositorio.salvar(new Usuario("Maria", "maria", "abcd", Perfil.ANALISTA));
        assertTrue(repositorio.autenticar("maria", "abcd").isPresent());
    }

    @Test
    void t04_autenticarComSenhaErradaDeveFalhar() {
        repositorio.salvar(new Usuario("Maria", "maria", "abcd", Perfil.ANALISTA));
        assertTrue(repositorio.autenticar("maria", "errada").isEmpty());
    }

    @Test
    void t05_autenticarUsuarioInexistenteDeveFalhar() {
        assertTrue(repositorio.autenticar("ninguem", "abcd").isEmpty());
        assertTrue(repositorio.autenticar(null, null).isEmpty());
    }

    @Test
    void t06_usuariosDevemPersistirNoArquivo() {
        repositorio.salvar(new Usuario("Maria", "maria", "abcd", Perfil.ANALISTA));

        UsuarioRepository recarregado = new UsuarioRepository(caminho);
        assertTrue(recarregado.autenticar("maria", "abcd").isPresent());
    }

    @Test
    void t07_usuariosPadraoNaoDevemDuplicar() {
        repositorio.criarUsuariosPadraoSeVazio();
        assertEquals(2, repositorio.quantidade());

        repositorio.criarUsuariosPadraoSeVazio();
        assertEquals(2, repositorio.quantidade());
    }

    @Test
    void t08_removerDeveTirarOUsuario() {
        repositorio.salvar(new Usuario("Maria", "maria", "abcd", Perfil.ANALISTA));
        assertTrue(repositorio.remover("maria"));
        assertFalse(repositorio.remover("maria"));
        assertEquals(0, repositorio.quantidade());
    }

    @Test
    void t09_atualizarDeveGravarASenhaNova() {
        Usuario maria = new Usuario("Maria", "maria", "abcd", Perfil.ANALISTA);
        repositorio.salvar(maria);
        maria.alterarSenha("abcd", "novaSenha");
        repositorio.atualizar(maria);

        UsuarioRepository recarregado = new UsuarioRepository(caminho);
        assertTrue(recarregado.autenticar("maria", "novaSenha").isPresent());
        assertTrue(recarregado.autenticar("maria", "abcd").isEmpty());
    }
}
