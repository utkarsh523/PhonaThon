package com.example.PhonaThon.dto;

public class SolveRequestDTO {
    private String userId;
    private String problemId;
    private long timeTaken;

    // Constructors
    public SolveRequestDTO() {}

    public SolveRequestDTO(String userId, String problemId, long timeTaken) {
        this.userId = userId;
        this.problemId = problemId;
        this.timeTaken = timeTaken;
    }

    // Getters and Setters
    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }

    public String getProblemId() { return problemId; }
    public void setProblemId(String problemId) { this.problemId = problemId; }

    public long getTimeTaken() { return timeTaken; }
    public void setTimeTaken(long timeTaken) { this.timeTaken = timeTaken; }
}