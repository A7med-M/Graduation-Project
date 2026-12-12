package com.block2.analysis;

import javax.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "topic_stat")
public class TopicStat {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "topic_stat_id")
    private Long topicStatId;

    @Column(name = "analysis_result_id", nullable = false)
    private Long analysisResultId;

    @Column(name = "topic", nullable = false, length = 100)
    private String topic;

    @Column(name = "solved_count")
    private Integer solvedCount;

    @Column(name = "average_rating", nullable = true)
    private Double averageRating;

    @Column(name = "rank")
    private Integer rankPosition;

    public TopicStat() {
    }

    public Long getTopicStatId() { return topicStatId; }
    public void setTopicStatId(Long v) { this.topicStatId = v; }
    public Long getAnalysisResultId() { return analysisResultId; }
    public void setAnalysisResultId(Long analysisResultId) { this.analysisResultId = analysisResultId; }
    public String getTopic() { return topic; }
    public void setTopic(String topic) { this.topic = topic; }
    public Integer getSolvedCount() { return solvedCount; }
    public void setSolvedCount(Integer solvedCount) { this.solvedCount = solvedCount; }
    public Double getAverageRating() { return averageRating; }
    public void setAverageRating(Double averageRating) { this.averageRating = averageRating; }
    public Integer getRankPosition() { return rankPosition; }
    public void setRankPosition(Integer rankPosition) { this.rankPosition = rankPosition; }
}
