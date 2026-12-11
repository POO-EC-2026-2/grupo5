package com.folium.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;

public class UsuarioTeste {

    private Usuario usuario;


    @BeforeEach
    void setUp() {
        usuario = new Usuario("Maria Silva", "Maria", "abcd", Perfil.ANALISTA);
    }

    @Test
    void t01_gettersDevemRetornarOsValoresDoConstrutor() {
        assertEquals("Maria Silva", usuario.getNome());
        assertEquals("maria", usuario.getLogin());
        assertEquals(Perfil.ANALISTA, usuario.getPerfil());
    }

    @Test
    void t02_senhaCorretaDeveConferir() {
        assertTrue(usuario.senhaConfere("abcd"));
    }

    @Test
    void t03_senhaErradaOuNulaNaoDeveConferir() {
        assertFalse(usuario.senhaConfere("xxxx"));
        assertFalse(usuario.senhaConfere(null));
    }

    @Test
    void t04_senhaCurtaDeveSerRecusada() {
        assertThrows(Exception.class, () -> new Usuario("Maria", "maria", "123", Perfil.ANALISTA));
    }

    @Test
    void t05_nomeVazioDeveSerRecusado() {
        assertThrows(Exception.class, () -> new Usuario("", "maria", "abcd", Perfil.ANALISTA));
    }

    @Test
    void t06_loginVazioDeveSerRecusado() {
        assertThrows(Exception.class, () -> new Usuario("Maria", "", "abcd", Perfil.ANALISTA));
    }

    @Test
    void t07_perfilNuloDeveSerRecusado() {
        assertThrows(Exception.class, () -> new Usuario("Maria", "maria", "abcd", null));
    }

    @Test
    void t08_alterarSenhaComSenhaAtualErradaDeveSerRecusado() {
        assertThrows(Exception.class, () -> usuario.alterarSenha("errada", "novaSenha"));
    }

    @Test
    void t09_alterarSenhaDeveValerASenhaNova() {
        usuario.alterarSenha("abcd", "novaSenha");
        assertTrue(usuario.senhaConfere("novaSenha"));
        assertFalse(usuario.senhaConfere("abcd"));
    }
}
