package com.example.PhonaThon.handler;

import com.example.PhonaThon.model.Problem;
import com.example.PhonaThon.model.User;
import org.springframework.stereotype.Component;

import java.util.*;
import java.util.stream.Collectors;

@Component("hybridRecommendationStrategy")
public class HybridRecommendationStrategy implements RecommendationStrategy {

    @Override
    public List<Problem> recommend(User user, Problem solvedProblem, List<Problem> availableProblems) {
        Set<String> solvedTags = solvedProblem.getTags();

        return availableProblems.stream()
                .filter(p -> !user.hasSolved(p.getId()))
                .map(p -> new AbstractMap.SimpleEntry<>(p, calculateHybridScore(solvedTags, p)))
                .sorted((e1, e2) -> Double.compare(e2.getValue(), e1.getValue()))
                .limit(5)
                .map(Map.Entry::getKey)
                .collect(Collectors.toList());
    }

    private double calculateHybridScore(Set<String> solvedTags, Problem problem) {
        Set<String> intersection = new HashSet<>(solvedTags);
        intersection.retainAll(problem.getTags());
        double tagScore = intersection.size() * 5.0;

        double popularityScore = Math.log(problem.getSolveCount() + 1) * 3.0;

        double difficultyScore = problem.getScore() * 0.02;

        return tagScore + popularityScore + difficultyScore;
    }
}