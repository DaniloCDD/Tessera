package io.tessera.core;

import com.fasterxml.jackson.databind.JsonNode;

import java.util.Iterator;
import java.util.Set;
import java.util.TreeSet;

public class PathExtractor {

    public static Set<String> caminhos(JsonNode no) {
        Set<String> resultado = new TreeSet<>();
        percorrer(no, "", false, resultado);
        return resultado;
    }

    public static Set<String> caminhosComValor(JsonNode no) {
        Set<String> resultado = new TreeSet<>();
        percorrer(no, "", true, resultado);
        return resultado;
    }

    private static void percorrer(JsonNode no, String caminho, boolean comValor, Set<String> resultado) {
        if (no.isObject()) {
            Iterator<String> nomes = no.fieldNames();
            while (nomes.hasNext()) {
                String nome = nomes.next();
                percorrer(no.get(nome), caminho + "/" + nome, comValor, resultado);
            }
        } else if (no.isArray()) {
            for (JsonNode item : no) {
                percorrer(item, caminho + "/*", comValor, resultado);
            }
        } else if (comValor) {
            resultado.add(caminho + "=" + no.toString());
        } else {
            resultado.add(caminho);
        }
    }
}