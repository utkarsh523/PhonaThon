package com.example.PhonaThon.handler;


import com.example.PhonaThon.model.Problem;
import com.example.PhonaThon.model.User;

import java.util.List;

public interface RecommendationStrategy {
    List<Problem> recommend(User user, Problem solvedProblem, List<Problem> availableProblems);
}