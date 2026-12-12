
package com.block2.analysis;

import javax.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "solved_problem")
public class SolvedProblem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "solved_problem_id")
    private Long solvedProblemId;

    @Column(name = "analysis_result_id", nullable = false)
    private Long analysisResultId;

    @Column(name = "contest_id", nullable = false)
    private Integer contestId;

    @Column(name = "problem_index", nullable = false, length = 8)
    private String problemIndex;

    @Column(name = "problem_name", length = 255)
    private String problemName;

    @Column(name = "rating", nullable = true)
    private Integer rating;

    @Column(name = "tags", length = 500)
    private String tags;

    @Column(name = "solved_at")
    private LocalDateTime solvedAt;

    public SolvedProblem() {
    }

    public Long getSolvedProblemId() { return solvedProblemId; }
    public void setSolvedProblemId(Long v) { this.solvedProblemId = v; }
    public Long getAnalysisResultId() { return analysisResultId; }
    public void setAnalysisResultId(Long analysisResultId) { this.analysisResultId = analysisResultId; }
    public Integer getContestId() { return contestId; }
    public void setContestId(Integer contestId) { this.contestId = contestId; }
    public String getProblemIndex() { return problemIndex; }
    public void setProblemIndex(String problemIndex) { this.problemIndex = problemIndex; }
    public String getProblemName() { return problemName; }
    public void setProblemName(String problemName) { this.problemName = problemName; }
    public Integer getRating() { return rating; }
    public void setRating(Integer rating) { this.rating = rating; }
    public String getTags() { return tags; }
    public void setTags(String tags) { this.tags = tags; }
    public LocalDateTime getSolvedAt() { return solvedAt; }
    public void setSolvedAt(LocalDateTime solvedAt) { this.solvedAt = solvedAt; }
}

