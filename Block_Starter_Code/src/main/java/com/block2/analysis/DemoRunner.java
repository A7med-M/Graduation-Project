package com.block2.analysis;
import java.util.Random;
import java.util.Comparator;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Component
public class DemoRunner implements CommandLineRunner {

    private final AnalysisResultRepository analysisResults;
    private final SolvedProblemRepository solvedProblems;
    private final TopicStatRepository topicStats;
    private final TopicStatService topicStatService;
    private static final String[] TOPICS = {
            "dp", "greedy", "math", "graphs", "strings", "sortings",
            "binary search", "trees", "dfs and similar", "number theory",
            "combinatorics", "geometry", "constructive algorithms",
            "implementation", "brute force", "two pointers",
            "data structures", "bitmasks", "hashing", "shortest paths"
    };

    public DemoRunner(AnalysisResultRepository analysisResults,
                      SolvedProblemRepository solvedProblems,
                      TopicStatRepository topicStats,
                      TopicStatService topicStatService) {
        this.analysisResults = analysisResults;
        this.solvedProblems = solvedProblems;
        this.topicStats = topicStats;
        this.topicStatService = topicStatService;

    }

    @Override
    public void run(String... args) {
        AnalysisResult ar = analysisResults.save(
                new AnalysisResult(1L, LocalDateTime.now(), FetchStatus.COMPLETE));
        Long arId = ar.getAnalysisResultId();

        Random random = new Random(42);
        List<SolvedProblem> problems = new ArrayList<>();
        for (int i = 0; i < 60; i++) {
            int tagCount = 1 + random.nextInt(3);
            List<String> picked = new ArrayList<>();
            while (picked.size() < tagCount) {
                String t = TOPICS[random.nextInt(TOPICS.length)];
                if (!picked.contains(t)) {
                    picked.add(t);
                }
            }
            String tags = String.join(",", picked);
            int rating = 800 + 100 * random.nextInt(15);
            problems.add(makeProblem(arId, 2000 + i, "A", "Problem " + (i + 1), rating, tags));
        }
        solvedProblems.saveAll(problems);

        topicStatService.saveTopicStats(arId, problems);

        List<TopicStat> stats = topicStats.findAll();
        stats.sort(Comparator.comparing(TopicStat::getRankPosition));
        for (TopicStat t : stats) {
            System.out.println("DEMO: rank=" + t.getRankPosition()
                    + " topic=" + t.getTopic()
                    + " count=" + t.getSolvedCount());
        }
    }

    private SolvedProblem makeProblem(Long arId, int contestId, String index,
                                      String name, Integer rating, String tags) {
        SolvedProblem p = new SolvedProblem();
        p.setAnalysisResultId(arId);
        p.setContestId(contestId);
        p.setProblemIndex(index);
        p.setProblemName(name);
        p.setRating(rating);
        p.setTags(tags);
        p.setSolvedAt(LocalDateTime.now());
        return p;
    }
}