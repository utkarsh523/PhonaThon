package com.example.PhonaThon.dto;


import com.example.PhonaThon.Enum.DifficultyLevel;

import java.util.Set;

public class ProblemResponseDTO {
    private String id;
    private String title;
    private String description;
    private Set<String> tags;
    private DifficultyLevel difficultyLevel;
    private int score;
    private int solveCount;
    private double averageTimeTaken;

    public ProblemResponseDTO(String id, String title, String description, Set<String> tags,
                              DifficultyLevel difficultyLevel, int score, int solveCount,
                              double averageTimeTaken) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.tags = tags;
        this.difficultyLevel = difficultyLevel;
        this.score = score;
        this.solveCount = solveCount;
        this.averageTimeTaken = averageTimeTaken;
    }

    public String getId() { return id; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public Set<String> getTags() { return tags; }
    public DifficultyLevel getDifficultyLevel() { return difficultyLevel; }
    public int getScore() { return score; }
    public int getSolveCount() { return solveCount; }
    public double getAverageTimeTaken() { return averageTimeTaken; }


}
