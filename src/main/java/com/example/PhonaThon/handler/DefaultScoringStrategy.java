package com.example.PhonaThon.handler;

import com.example.PhonaThon.model.Problem;
import org.springframework.stereotype.Component;

@Component("defaultScoringStrategy")
public class DefaultScoringStrategy implements ScoringStrategy {

    @Override
    public int calculateScore(Problem problem, long timeTaken) {
        return problem.getScore();
    }
}