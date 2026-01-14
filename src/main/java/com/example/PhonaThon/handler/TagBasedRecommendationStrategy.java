package com.example.PhonaThon.handler;

import com.example.PhonaThon.model.Problem;
import com.example.PhonaThon.model.User;
import org.springframework.stereotype.Component;

import java.util.*;
import java.util.stream.Collectors;

@Component("tagBasedRecommendationStrategy")
public class TagBasedRecommendationStrategy implements RecommendationStrategy {

    @Override
    public List<Problem> recommend(User user, Problem solvedProblem, List<Problem> availableProblems) {
        Set<String> solvedTags = solvedProblem.getTags();

        return availableProblems.stream()
                .filter(p -> !user.hasSolved(p.getId()))
                .map(p -> new AbstractMap.SimpleEntry<>(p, calculateSimilarity(solvedTags, p.getTags())))
                .sorted((e1, e2) -> Integer.compare(e2.getValue(), e1.getValue()))
                .limit(5)
                .map(Map.Entry::getKey)
                .collect(Collectors.toList());
    }

    private int calculateSimilarity(Set<String> tags1, Set<String> tags2) {
        Set<String> intersection = new HashSet<>(tags1);
        intersection.retainAll(tags2);
        return intersection.size();
    }
}