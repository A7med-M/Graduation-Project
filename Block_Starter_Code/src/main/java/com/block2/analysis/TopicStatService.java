package com.block2.analysis;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.ArrayList;

@Service
public class TopicStatService {
    private final TopicStatRepository topicStatRepository;
    private final TagCounter tagCounter = new TagCounter();

    public TopicStatService(TopicStatRepository topicStatRepository) {
        this.topicStatRepository = topicStatRepository;
    }

    public void saveTopicStats(Long analysisResultId, List<SolvedProblem> problems) {
        Map<String, Integer> counts = tagCounter.countTags(problems);
        List<Map.Entry<String, Integer>> entries = new ArrayList<>(counts.entrySet());
        entries.sort((a, b) -> b.getValue() - a.getValue());
        int rank = 1;
        for (Map.Entry<String, Integer> entry : entries) {
            TopicStat stat = new TopicStat();
            stat.setAnalysisResultId(analysisResultId);
            stat.setTopic(entry.getKey());
            stat.setSolvedCount(entry.getValue());
            stat.setRankPosition(rank);
            topicStatRepository.save(stat);
            rank++;
        }
    }
}