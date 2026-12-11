package com.folium.util;

import com.folium.model.Perfil;
import com.folium.model.Usuario;

public class Sessao {
    private static Usuario usuarioLogado;

    public static void iniciar(Usuario usuario) {
        usuarioLogado = usuario;
    }

    public static void encerrar() {
        usuarioLogado = null;
    }

    public static Usuario getUsuarioLogado() {
        return usuarioLogado;
    }

    public static boolean temUsuarioLogado() {
        return usuarioLogado != null;
    }

    public static boolean ehColetor() {
        return usuarioLogado != null && usuarioLogado.getPerfil() == Perfil.COLETOR;
    }

    public static boolean ehAnalista() {
        return usuarioLogado != null && usuarioLogado.getPerfil() == Perfil.ANALISTA;
    }
}
