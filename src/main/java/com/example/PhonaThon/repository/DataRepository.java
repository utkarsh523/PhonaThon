package com.example.PhonaThon.repository;

import com.example.PhonaThon.Enum.DifficultyLevel;
import com.example.PhonaThon.model.Problem;
import com.example.PhonaThon.model.User;
import org.springframework.stereotype.Repository;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

@Repository
public class DataRepository {

    private final Map<String, Problem> problems = new ConcurrentHashMap<>();
    private final Map<String, User> users = new ConcurrentHashMap<>();

//    private final AtomicInteger problemIdCounter = new AtomicInteger(1);
//    private final AtomicInteger userIdCounter = new AtomicInteger(1);
//
//    public Problem createProblem(String title, String description, Set<String> tags,
//                                 DifficultyLevel difficultyLevel, int score) {
//
//        String id = "P" + problemIdCounter.getAndIncrement(); // P1, P2...
//
//        Problem problem = new Problem(id, title, description, tags, difficultyLevel, score);
//        problems.put(id, problem);
//
//        return problem;
//    }


    public void saveProblem(Problem problem) {
        problems.put(problem.getId(), problem);
    }

    public Optional<Problem> findProblemById(String id) {
        return Optional.ofNullable(problems.get(id));
    }

    public List<Problem> findAllProblems() {
        return new ArrayList<>(problems.values());
    }

    public boolean problemExists(String id) {
        return problems.containsKey(id);
    }

    public void saveUser(User user) {
        users.put(user.getId(), user);
    }

    public Optional<User> findUserById(String id) {
        return Optional.ofNullable(users.get(id));
    }

    public List<User> findAllUsers() {
        return new ArrayList<>(users.values());
    }

    public boolean userExists(String id) {
        return users.containsKey(id);
    }

    public Map<String, Integer> getDepartmentScores() {
        Map<String, Integer> departmentScores = new HashMap<>();
        for (User user : users.values()) {
            departmentScores.merge(user.getDepartment(), user.getTotalScore(), Integer::sum);
        }
        return departmentScores;
    }

    public List<User> findUsersByDepartment(String department) {
        List<User> departmentUsers = new ArrayList<>();
        for (User user : users.values()) {
            if (user.getDepartment().equals(department)) {
                departmentUsers.add(user);
            }
        }
        return departmentUsers;
    }
}