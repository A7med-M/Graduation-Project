
package com.block2.analysis;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class AnalysisResultRepositoryTest {

    @Autowired
    private AnalysisResultRepository repository;

    @Test
    void saveAndReadBack() {
        AnalysisResult saved = repository.save(
                new AnalysisResult(42L, LocalDateTime.now(), FetchStatus.COMPLETE));
        assertNotNull(saved.getAnalysisResultId());
        AnalysisResult found = repository.findById(saved.getAnalysisResultId()).orElseThrow();
        assertEquals(42L, found.getUserId());
        assertEquals(FetchStatus.COMPLETE, found.getFetchStatus());
    }
}

