package io.tessera.normalizer;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class JsonNormalizerTest {

    @Test
    void ignoraCamposVolateisEOrdemDoArray() throws Exception {
        String a = "{\"requestId\":\"abc\",\"serverTime\":1,\"items\":[{\"id\":1},{\"id\":2}]}";
        String b = "{\"serverTime\":999,\"requestId\":\"xyz\",\"items\":[{\"id\":2},{\"id\":1}]}";

        assertEquals(JsonNormalizer.normalize(a), JsonNormalizer.normalize(b));
    }
}