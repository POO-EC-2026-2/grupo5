package com.folium.util;

import com.folium.repository.AmostraRepository;
import com.folium.repository.UsuarioRepository;

public class Dados {
    private static final AmostraRepository amostras = new AmostraRepository();
    private static final UsuarioRepository usuarios = new UsuarioRepository();

    public static AmostraRepository getAmostras() { return amostras; }
    public static UsuarioRepository getUsuarios() { return usuarios; }
}
