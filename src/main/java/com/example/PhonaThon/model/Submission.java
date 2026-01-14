package com.example.PhonaThon.model;

import java.time.LocalDateTime;

public class Submission {
    private String problemId;
    private int scoreAwarded;
    private long timeTaken;

    public Submission(String userId, String problemId, long timeTaken, int scoreAwarded) {
        this.problemId = problemId;
        this.timeTaken = timeTaken;
        this.scoreAwarded = scoreAwarded;
    }

    public String getProblemId() { return problemId; }
    public int getScoreAwarded() { return scoreAwarded; }
    public long getTimeTaken() { return timeTaken; }

}