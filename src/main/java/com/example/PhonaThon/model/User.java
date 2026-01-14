package com.example.PhonaThon.model;

import java.util.*;

public class User {
    private String id;
    private String name;
    private String department;
    private int totalScore;
    private Map<String, Submission> solvedProblems; // problemId -> Submission

    public User(String id, String name, String department) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.totalScore = 0;
        this.solvedProblems = new HashMap<>();
    }

    public void addSolvedProblem(String problemId, Submission submission) {
        if (!solvedProblems.containsKey(problemId)) {
            solvedProblems.put(problemId, submission);
            this.totalScore += submission.getScoreAwarded();
        }
    }

    public boolean hasSolved(String problemId) {
        return solvedProblems.containsKey(problemId);
    }

    public List<Submission> getSolvedProblemsList() {
        return new ArrayList<>(solvedProblems.values());
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getDepartment() { return department; }
    public int getTotalScore() { return totalScore; }
    public Map<String, Submission> getSolvedProblems() { return solvedProblems; }


}