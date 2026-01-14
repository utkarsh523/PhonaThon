package com.example.PhonaThon.dto;

import java.util.List;

public class SolveResponseDTO {
    private boolean success;
    private int scoreAwarded;
    private int totalScore;
    private List<String> recommendedProblems;

    public SolveResponseDTO(boolean success, int scoreAwarded, int totalScore,
                            List<String> recommendedProblems) {
        this.success = success;
        this.scoreAwarded = scoreAwarded;
        this.totalScore = totalScore;
        this.recommendedProblems = recommendedProblems;
    }

    public boolean isSuccess() { return success; }
    public int getScoreAwarded() { return scoreAwarded; }
    public int getTotalScore() { return totalScore; }
    public List<String> getRecommendedProblems() { return recommendedProblems; }

}