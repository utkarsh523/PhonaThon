package com.example.PhonaThon.handler;

import com.example.PhonaThon.model.Problem;

public interface ScoringStrategy {
    int calculateScore(Problem problem, long timeTaken);
}
