package com.block2.analysis;

/** State of one Codeforces fetch. A missing or incomplete fetch is never counted as zero solves. */
public enum FetchStatus {
    PENDING, COMPLETE, INCOMPLETE, FAILED
}

