package com.folium.util;

import com.folium.repository.AmostraRepository;
import com.folium.repository.UsuarioRepository;

// Guarda UM repositório de cada tipo para o sistema inteiro usar.
// Se cada tela criasse o seu próprio "new AmostraRepository()", cada uma teria
// uma lista na memória e uma não enxergaria o que a outra salvou.
// Uso nas telas: Dados.getAmostras().salvar(amostra);
public class Dados {
    private static final AmostraRepository amostras = new AmostraRepository();
    private static final UsuarioRepository usuarios = new UsuarioRepository();

    public static AmostraRepository getAmostras() { return amostras; }
    public static UsuarioRepository getUsuarios() { return usuarios; }
}
