package com.folium.model;

import java.io.Serializable;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

public class Usuario implements Serializable {
    private static final long serialVersionUID = 1L;

    private String nome;
    private String login;
    private String senhaHash;
    private Perfil perfil;

    public Usuario(String nome, String login, String senha, Perfil perfil) {
        setNome(nome);

        if (login == null || login.isBlank()) {
            throw new IllegalArgumentException("Login é obrigatório");
        }
        // colocamos assim para guardar o login sempre em minusculo para evitar problemas de login
        this.login = login.trim().toLowerCase();

        validarSenha(senha);
        this.senhaHash = gerarHash(senha);

        setPerfil(perfil);
    }

    // confere se a senha ta correta
    public boolean senhaConfere(String senha) {
        if (senha == null) {
            return false;
        }
        return senhaHash.equals(gerarHash(senha));
    }

    public void alterarSenha(String senhaAtual, String novaSenha) {
        if (!senhaConfere(senhaAtual)) {
            throw new IllegalArgumentException("Senha atual incorreta");
        }
        validarSenha(novaSenha);
        this.senhaHash = gerarHash(novaSenha);
    }

    public String getNome() { return nome; }
    public String getLogin() { return login; }
    public Perfil getPerfil() { return perfil; }

    public void setNome(String nome) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("Nome é obrigatório");
        }
        this.nome = nome.trim();
    }

    public void setPerfil(Perfil perfil) {
        if (perfil == null) {
            throw new IllegalArgumentException("Perfil é obrigatório");
        }
        this.perfil = perfil;
    }

    private void validarSenha(String senha) {
        if (senha == null || senha.isBlank()) {
            throw new IllegalArgumentException("Senha é obrigatória");
        }
        if (senha.length() < 4) {
            throw new IllegalArgumentException("A senha deve ter pelo menos 4 caracteres");
        }
    }

    private static String gerarHash(String texto) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] bytes = md.digest(texto.getBytes(StandardCharsets.UTF_8));

            StringBuilder resultado = new StringBuilder();
            for (byte b : bytes) {
                resultado.append(String.format("%02x", b));
            }
            return resultado.toString();
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException("Algoritmo SHA-256 não encontrado", e);
        }
    }
}
