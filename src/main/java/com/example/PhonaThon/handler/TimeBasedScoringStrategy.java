package com.example.PhonaThon.handler;

import com.example.PhonaThon.model.Problem;
import org.springframework.stereotype.Component;

@Component("timeBasedScoringStrategy")
public class TimeBasedScoringStrategy implements ScoringStrategy {

    @Override
    public int calculateScore(Problem problem, long timeTaken) {
        double avgTime = problem.getAverageTimeTaken();
        if (avgTime == 0) {
            return problem.getScore();
        }

        double timeRatio = avgTime / timeTaken;
        if (timeRatio > 1.5) {
            return (int) (problem.getScore() * 1.2);
        } else if (timeRatio > 1.0) {
            return (int) (problem.getScore() * 1.1);
        } else if (timeRatio < 0.5) {
            return (int) (problem.getScore() * 0.8);
        }

        return problem.getScore();
    }
}