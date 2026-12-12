package com.block2.analysis;

import javax.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "analysis_result") // name table
public class AnalysisResult {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // number id -> 1 2 3 4
    @Column(name = "analysis_result_id")
    private Long analysisResultId;            // BIGINT, PK

    @Column(name = "user_id", nullable = false)
    private Long userId;                      // BIGINT, FK to the user table (Block 1), plain id for now

    @Column(name = "analyzed_at")
    private LocalDateTime analyzedAt;         // TIMESTAMP

    @Enumerated(EnumType.STRING)
    @Column(name = "fetch_status", length = 16, nullable = false)
    private FetchStatus fetchStatus;          // VARCHAR(16)

    protected AnalysisResult() {              // required by JPA
    }

    public AnalysisResult(Long userId, LocalDateTime analyzedAt, FetchStatus fetchStatus) {
        this.userId = userId;
        this.analyzedAt = analyzedAt;
        this.fetchStatus = fetchStatus;
    }

    public Long getAnalysisResultId() { return analysisResultId; }
    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }
    public LocalDateTime getAnalyzedAt() { return analyzedAt; }
    public void setAnalyzedAt(LocalDateTime analyzedAt) { this.analyzedAt = analyzedAt; }
    public FetchStatus getFetchStatus() { return fetchStatus; }
    public void setFetchStatus(FetchStatus fetchStatus) { this.fetchStatus = fetchStatus; }
}

