package com.block2.analysis;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

/** Runs once at startup: saves one row and prints it, to prove the database works. */
@Component
public class StartupCheck implements CommandLineRunner {

    private final AnalysisResultRepository repository;

    public StartupCheck(AnalysisResultRepository repository) {
        this.repository = repository;
    }

    @Override
    public void run(String... args) {
        AnalysisResult saved = repository.save(
                new AnalysisResult(1L, LocalDateTime.now(), FetchStatus.PENDING));
        System.out.println("STARTUP CHECK OK: saved AnalysisResult id=" + saved.getAnalysisResultId()
                + ", status=" + saved.getFetchStatus() + ", rows in table=" + repository.count());
    }
}

