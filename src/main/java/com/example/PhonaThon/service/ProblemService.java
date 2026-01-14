package com.example.PhonaThon.service;

import com.example.PhonaThon.Enum.DifficultyLevel;
import com.example.PhonaThon.dto.ProblemResponseDTO;
import com.example.PhonaThon.exception.ProblemAlreadyExistsException;
import com.example.PhonaThon.exception.ProblemNotFoundException;
import com.example.PhonaThon.model.Problem;
import com.example.PhonaThon.repository.DataRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class ProblemService {

    @Autowired
    private DataRepository repository;

    public Problem addProblem(String id, String title, String description,
                              Set<String> tags, DifficultyLevel difficulty, int score) {
        if (repository.problemExists(id)) {
            throw new ProblemAlreadyExistsException("Problem with ID " + id + " already exists");
        }

        Problem problem = new Problem(id, title, description, tags, difficulty, score);
        repository.saveProblem(problem);
        System.out.println("Problem added successfully: " + problem);
        return problem;
    }

    public List<ProblemResponseDTO> fetchProblems(DifficultyLevel difficulty, String tag, String sortBy) {
        List<Problem> problems = repository.findAllProblems();

        if (difficulty != null) {
            problems = problems.stream()
                    .filter(p -> p.getDifficultyLevel() == difficulty)
                    .collect(Collectors.toList());
        }

        if (tag != null && !tag.isEmpty()) {
            problems = problems.stream()
                    .filter(p -> p.getTags().contains(tag))
                    .collect(Collectors.toList());
        }

        if (sortBy != null) {
            switch (sortBy.toLowerCase()) {
                case "score":
                    problems.sort(Comparator.comparingInt(Problem::getScore).reversed());
                    break;
                case "difficulty":
                    problems.sort(Comparator.comparingInt(p -> p.getDifficultyLevel().ordinal()));
                    break;
                case "popularity":
                    problems.sort(Comparator.comparingInt(Problem::getSolveCount).reversed());
                    break;
                default:
                    problems.sort(Comparator.comparing(Problem::getTitle));
            }
        }

        return problems.stream()
                .map(this::convertToProblemResponseDTO)
                .collect(Collectors.toList());
    }

    public Problem getProblemById(String problemId) {
        return repository.findProblemById(problemId)
                .orElseThrow(() -> new ProblemNotFoundException("Problem not found: " + problemId));
    }

    public List<Problem> getAllProblems() {
        return repository.findAllProblems();
    }

    public void likeProblem(String problemId) {
        Problem problem = getProblemById(problemId);
        problem.incrementLikeCount();
    }

    public List<Problem> getTopLikedProblems(String tag, int limit) {
        return repository.findAllProblems().stream()
                .filter(p -> tag == null || p.getTags().contains(tag))
                .sorted(Comparator.comparingInt(Problem::getLikeCount).reversed())
                .limit(limit)
                .collect(Collectors.toList());
    }

    private ProblemResponseDTO convertToProblemResponseDTO(Problem problem) {
        return new ProblemResponseDTO(
                problem.getId(),
                problem.getTitle(),
                problem.getDescription(),
                problem.getTags(),
                problem.getDifficultyLevel(),
                problem.getScore(),
                problem.getSolveCount(),
                problem.getAverageTimeTaken()
        );
    }
}
