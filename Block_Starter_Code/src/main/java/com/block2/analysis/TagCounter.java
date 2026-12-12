package com.block2.analysis;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class TagCounter {

    public Map<String, Integer> countTags(List<SolvedProblem> problems) {
        Map<String, Integer> counts = new HashMap<>();
        for (SolvedProblem p : problems) {
            if (p.getTags() == null || p.getTags().isEmpty()) {
                continue;
            }
            String[] tags = p.getTags().split(",");
            for (String tag : tags) {
                String t = tag.trim();
                counts.put(t, counts.getOrDefault(t, 0) + 1);
            }
        }
        return counts;
    }
}