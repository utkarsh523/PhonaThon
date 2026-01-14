package com.example.PhonaThon.service;

import com.example.PhonaThon.Enum.LeaderboardType;
import com.example.PhonaThon.dto.DepartmentLeaderboardDTO;
import com.example.PhonaThon.dto.UserLeaderboardDTO;
import com.example.PhonaThon.model.Submission;
import com.example.PhonaThon.model.User;
import com.example.PhonaThon.repository.DataRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class LeaderboardService {

    @Autowired
    private DataRepository repository;

    public List<?> displayLeaderboard(LeaderboardType type, int topN) {
        if (type == LeaderboardType.USER) {
            return getUserLeaderboard(topN);
        } else {
            return getDepartmentLeaderboard(topN);
        }
    }

//    private List<UserLeaderboardDTO> getUserLeaderboard(int topN) {
//        List<User> users = repository.findAllUsers();
//
//        return users.stream()
//                .sorted(Comparator.comparingInt(User::getTotalScore).reversed())
//                .limit(topN)
//                .map(this::convertToUserLeaderboardDTO)
//                .collect(Collectors.toList());
//    }
   // if scores are same then we are fetching those user who have solved it earlier.
    private List<UserLeaderboardDTO> getUserLeaderboard(int topN) {
        List<User> users = repository.findAllUsers();

        return users.stream()
                .sorted(Comparator
                        .comparingInt(User::getTotalScore).reversed()
                        .thenComparingLong(this::getTotalTimeTaken))
                .limit(topN)
                .map(this::convertToUserLeaderboardDTO)
                .collect(Collectors.toList());
    }

    private long getTotalTimeTaken(User user) {
        return user.getSolvedProblemsList().stream()
                .mapToLong(Submission::getTimeTaken)
                .sum();
    }

    private List<DepartmentLeaderboardDTO> getDepartmentLeaderboard(int topN) {
        Map<String, Integer> departmentScores = repository.getDepartmentScores();

        return departmentScores.entrySet().stream()
                .sorted(Map.Entry.<String, Integer>comparingByValue().reversed())
                .limit(topN)
                .map(entry -> new DepartmentLeaderboardDTO(
                        entry.getKey(),
                        entry.getValue(),
                        repository.findUsersByDepartment(entry.getKey()).size()
                ))
                .collect(Collectors.toList());
    }


    private UserLeaderboardDTO convertToUserLeaderboardDTO(User user) {
        List<String> solvedProblemTitles = user.getSolvedProblemsList().stream()
                .map(Submission::getProblemId)
                .collect(Collectors.toList());

        return new UserLeaderboardDTO(
                user.getName(),
                user.getDepartment(),
                user.getTotalScore(),
                user.getSolvedProblems().size(),
                solvedProblemTitles
        );
    }
}
