package io.tessera.normalizer;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

public class JsonNormalizer {

    private static final ObjectMapper MAPPER = new ObjectMapper();

    private static final List<String> CAMPOS_VOLATEIS =
            List.of("timestamp", "requestid", "traceid", "csrf", "nonce", "servertime");

    public static JsonNode normalize(String json) throws Exception {
        JsonNode arvore = MAPPER.readTree(json);
        return normalizarNo(arvore);
    }

    private static JsonNode normalizarNo(JsonNode no) {
        if (no.isObject()) {
            return normalizarObjeto(no);
        }
        if (no.isArray()) {
            return normalizarArray(no);
        }
        return no;
    }

    private static JsonNode normalizarObjeto(JsonNode objeto) {
        List<String> nomes = new ArrayList<>();
        Iterator<String> iterador = objeto.fieldNames();
        while (iterador.hasNext()) {
            nomes.add(iterador.next());
        }
        Collections.sort(nomes);

        ObjectNode resultado = MAPPER.createObjectNode();
        for (String nome : nomes) {
            JsonNode valor = objeto.get(nome);

            if (CAMPOS_VOLATEIS.contains(nome.toLowerCase())) {
                resultado.put(nome, "__VOLATILE__");
            } else {
                resultado.set(nome, normalizarNo(valor));
            }
        }
        return resultado;
    }

    private static JsonNode normalizarArray(JsonNode array) {
        List<JsonNode> itens = new ArrayList<>();
        for (JsonNode item : array) {
            itens.add(normalizarNo(item));
        }

        // limpa primeiro e ordena depois, se não campos voláteis atrapalham a ordem
        itens.sort((a, b) -> a.toString().compareTo(b.toString()));

        ArrayNode resultado = MAPPER.createArrayNode();
        for (JsonNode item : itens) {
            resultado.add(item);
        }
        return resultado;
    }
}