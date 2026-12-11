package io.tessera.normalizer;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.JsonNodeFactory;
import com.fasterxml.jackson.databind.node.ObjectNode;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Set;

public class JsonNormalizer {

    private static final ObjectMapper MAPPER = new ObjectMapper();
    private static final Set<String> VOLATILE =
            Set.of("timestamp", "requestid", "traceid", "csrf", "nonce", "servertime");

    public static JsonNode normalize(String json) throws Exception {
        return normalize(MAPPER.readTree(json));
    }

    private static JsonNode normalize(JsonNode node) {
        if (node.isObject()) {
            ObjectNode out = JsonNodeFactory.instance.objectNode();
            List<String> names = new ArrayList<>();
            node.fieldNames().forEachRemaining(names::add);
            names.sort(String::compareTo);
            for (String name : names) {
                if (VOLATILE.contains(name.toLowerCase())) {
                    out.put(name, "__VOLATILE__");
                } else {
                    out.set(name, normalize(node.get(name)));
                }
            }
            return out;
        }
        if (node.isArray()) {
            List<JsonNode> items = new ArrayList<>();
            node.forEach(n -> items.add(normalize(n)));
            items.sort(Comparator.comparing(JsonNode::toString));
            ArrayNode out = JsonNodeFactory.instance.arrayNode();
            items.forEach(out::add);
            return out;
        }
        return node;
    }
}