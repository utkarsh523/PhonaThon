package com.example.PhonaThon.dto;

public class DepartmentLeaderboardDTO {
    private String departmentName;
    private int totalScore;
    private int employeeCount;

    public DepartmentLeaderboardDTO(String departmentName, int totalScore, int employeeCount) {
        this.departmentName = departmentName;
        this.totalScore = totalScore;
        this.employeeCount = employeeCount;
    }

    public String getDepartmentName() { return departmentName; }
    public int getTotalScore() { return totalScore; }
    public int getEmployeeCount() { return employeeCount; }

}