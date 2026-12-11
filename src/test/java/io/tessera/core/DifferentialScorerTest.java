package io.tessera.core;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Set;
import org.junit.jupiter.api.Test;

class DifferentialScorerTest {

    @Test
    void jaccardBasico() {
        assertEquals(1.0, DifferentialScorer.jaccard(Set.of("a", "b"), Set.of("a", "b")));
        assertEquals(0.5, DifferentialScorer.jaccard(Set.of("a", "b"), Set.of("a", "b", "c", "d")));
        assertEquals(0.0, DifferentialScorer.jaccard(Set.of("a"), Set.of("b")));
        assertEquals(0.0, DifferentialScorer.jaccard(Set.of(), Set.of("a")));
        assertEquals(0.0, DifferentialScorer.jaccard(Set.of(), Set.of()));
    }
}