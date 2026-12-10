package com.folium.util;

import com.folium.model.Amostra;
import com.folium.model.AmostraFolha;
import javafx.collections.FXCollections;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.util.StringConverter;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Formularios {

    private static final DateTimeFormatter FORMATO_DATA = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    public static String exigir(String texto, String nomeDoCampo) {
        if (texto == null || texto.isBlank()) {
            throw new IllegalArgumentException(nomeDoCampo + " é obrigatório.");
        }
        return texto.trim();
    }

    public static int lerInteiro(String texto, String nomeDoCampo) {
        try {
            return Integer.parseInt(exigir(texto, nomeDoCampo));
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(nomeDoCampo + " deve ser um número inteiro.");
        }
    }

    public static double lerDecimal(String texto, String nomeDoCampo) {
        try {
            return Double.parseDouble(exigir(texto, nomeDoCampo).replace(",", "."));
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(nomeDoCampo + " deve ser um número.");
        }
    }

    public static String lerData(DatePicker campo, String nomeDoCampo) {
        LocalDate data = campo.getValue();
        if (data == null) {
            throw new IllegalArgumentException(nomeDoCampo + " é obrigatória.");
        }
        return data.format(FORMATO_DATA);
    }

    public static void conferirPeriodo(DatePicker inicio, DatePicker fim) {
        if (fim.getValue().isBefore(inicio.getValue())) {
            throw new IllegalArgumentException("A data de fim não pode ser antes da data de início.");
        }
    }

    public static String tipoDe(Amostra amostra) {
        if (amostra instanceof AmostraFolha) {
            return "Folha";
        }
        return "Solo";
    }

    public static List<Amostra> amostrasComStatus(String status) {
        List<Amostra> resultado = new ArrayList<>();
        for (Amostra a : Dados.getAmostras().listarTodas()) {
            if (a.getStatus().equals(status)) {
                resultado.add(a);
            }
        }
        resultado.sort(Comparator.comparingInt(Amostra::getCodigoAmostra));
        return resultado;
    }

    public static void prepararCombo(ComboBox<Amostra> combo, List<Amostra> amostras) {
        combo.setItems(FXCollections.observableArrayList(amostras));
        combo.setConverter(new StringConverter<Amostra>() {
            @Override
            public String toString(Amostra a) {
                if (a == null) {
                    return "";
                }
                return "#" + a.getCodigoAmostra() + " - " + a.getMunicipioColeta() + " (" + tipoDe(a) + ")";
            }

            @Override
            public Amostra fromString(String texto) {
                return null;
            }
        });
    }
}
