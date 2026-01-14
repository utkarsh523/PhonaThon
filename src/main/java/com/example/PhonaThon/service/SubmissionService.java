package com.example.PhonaThon.service;

import com.example.PhonaThon.dto.SolveResponseDTO;
import com.example.PhonaThon.handler.RecommendationStrategy;
import com.example.PhonaThon.handler.ScoringStrategy;
import com.example.PhonaThon.model.Problem;
import com.example.PhonaThon.model.Submission;
import com.example.PhonaThon.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class SubmissionService {

    @Autowired
    private UserService userService;

    @Autowired
    private ProblemService problemService;

    @Autowired
    @Qualifier("timeBasedScoringStrategy")
    private ScoringStrategy scoringStrategy;

    @Autowired
    @Qualifier("tagBasedRecommendationStrategy")
    private RecommendationStrategy recommendationStrategy;

    @Autowired
    @Qualifier("hybridRecommendationStrategy")
    private RecommendationStrategy hybridRecommendationStrategy;

    public SolveResponseDTO solve(String userId, String problemId, long timeTaken) {
        User user = userService.getUserById(userId);
        Problem problem = problemService.getProblemById(problemId);

        int scoreAwarded = scoringStrategy.calculateScore(problem, timeTaken);

        Submission submission = new Submission(userId, problemId, timeTaken, scoreAwarded);

        user.addSolvedProblem(problemId, submission);

        problem.incrementSolveCount(timeTaken);

        System.out.println("Problem solved: " + user.getName() + " solved " + problem.getTitle() +
                " (Score: " + scoreAwarded + ", Time: " + timeTaken + "s)");

        List<Problem> recommendations = recommendationStrategy.recommend(
                user, problem, problemService.getAllProblems());

        return new SolveResponseDTO(
                true,
                scoreAwarded,
                user.getTotalScore(),
                recommendations.stream().map(Problem::getTitle).collect(Collectors.toList())
        );
    }

    public List<Submission> fetchSolvedProblems(String userId) {
        User user = userService.getUserById(userId);
        return user.getSolvedProblemsList();
    }

}