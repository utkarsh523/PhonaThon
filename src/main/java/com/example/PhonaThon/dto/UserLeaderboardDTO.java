package com.example.PhonaThon.dto;

import java.util.List;

public class UserLeaderboardDTO {
    private String name;
    private String department;
    private int totalScore;
    private int problemsSolved;
    private List<String> solvedProblems;

    public UserLeaderboardDTO(String name, String department, int totalScore,
                              int problemsSolved, List<String> solvedProblems) {
        this.name = name;
        this.department = department;
        this.totalScore = totalScore;
        this.problemsSolved = problemsSolved;
        this.solvedProblems = solvedProblems;
    }

    public String getName() { return name; }
    public String getDepartment() { return department; }
    public int getTotalScore() { return totalScore; }
    public int getProblemsSolved() { return problemsSolved; }
    public List<String> getSolvedProblems() { return solvedProblems; }

}