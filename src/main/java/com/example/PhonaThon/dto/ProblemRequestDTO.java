package com.example.PhonaThon.dto;


import com.example.PhonaThon.Enum.DifficultyLevel;

import java.util.Set;

public class ProblemRequestDTO {
    private String id;
    private String title;
    private String description;
    private Set<String> tags;
    private DifficultyLevel difficultyLevel;
    private int score;

    public ProblemRequestDTO() {}

    public ProblemRequestDTO(String id, String title, String description, Set<String> tags,
                             DifficultyLevel difficultyLevel, int score) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.tags = tags;
        this.difficultyLevel = difficultyLevel;
        this.score = score;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public Set<String> getTags() { return tags; }
    public void setTags(Set<String> tags) { this.tags = tags; }

    public DifficultyLevel getDifficultyLevel() { return difficultyLevel; }
    public void setDifficultyLevel(DifficultyLevel difficultyLevel) {
        this.difficultyLevel = difficultyLevel;
    }

    public int getScore() { return score; }
    public void setScore(int score) { this.score = score; }
}
