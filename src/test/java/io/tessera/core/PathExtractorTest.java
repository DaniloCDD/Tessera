package io.tessera.core;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.fasterxml.jackson.databind.JsonNode;
import java.util.Set;
import org.junit.jupiter.api.Test;

class PathExtractorTest {

    @Test
    void extraiCaminhosComCuringaNoArray() throws Exception {
        JsonNode no = JsonNormalizer.normalize(
                "{\"data\":{\"cpf\":\"1\"},\"items\":[{\"id\":1},{\"id\":2}]}");

        assertEquals(Set.of("/data/cpf", "/items/*/id"), PathExtractor.caminhos(no));
        assertEquals(
                Set.of("/data/cpf=\"1\"", "/items/*/id=1", "/items/*/id=2"),
                PathExtractor.caminhosComValor(no));
    }

    @Test
    void objetoEArrayVaziosNaoTemCaminhos() throws Exception {
        assertTrue(PathExtractor.caminhos(JsonNormalizer.normalize("{}")).isEmpty());
        assertTrue(PathExtractor.caminhos(JsonNormalizer.normalize("[]")).isEmpty());
    }
}