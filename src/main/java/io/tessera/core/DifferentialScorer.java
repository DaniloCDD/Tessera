package io.tessera.core;

import java.util.HashSet;
import java.util.Set;

public class DifferentialScorer {
    public static double jaccard(Set<String> a, Set<String> b) {
        if(a == null || b == null || a.isEmpty() || b.isEmpty()){
            return 0.00;
        }

        Set<String> intersection = new HashSet<>(a);
        intersection.retainAll(b);

        Set<String> union = new HashSet<>(a);
        union.addAll(b);

        return (double) intersection.size() / union.size();
    }
}
