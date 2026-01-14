package com.example.PhonaThon.model;


import com.example.PhonaThon.Enum.DifficultyLevel;

import java.util.*;

public class Problem {
    private String id;  //"P" + 1 ==  p1
    private String title;
    private String description;
    private Set<String> tags;
    private DifficultyLevel difficultyLevel;
    private int score;
    private int solveCount;
    private long totalTimeTaken; // in seconds
    private int likeCount;

    public Problem(String id, String title, String description, Set<String> tags,
                   DifficultyLevel difficultyLevel, int score) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.tags = tags;
        this.difficultyLevel = difficultyLevel;
        this.score = score;
        this.solveCount = 0;
        this.totalTimeTaken = 0;
        this.likeCount = 0;
    }

    public double getAverageTimeTaken() {
        return solveCount == 0 ? 0.0 : (double) totalTimeTaken / solveCount;
    }

    public void incrementSolveCount(long timeTaken) {
        this.solveCount++;
        this.totalTimeTaken += timeTaken;
    }

    public void incrementLikeCount() {
        this.likeCount++;
    }


    public String getId() { return id; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public Set<String> getTags() { return tags; }
    public DifficultyLevel getDifficultyLevel() { return difficultyLevel; }
    public int getScore() { return score; }
    public int getSolveCount() { return solveCount; }
    public int getLikeCount() { return likeCount; }


}