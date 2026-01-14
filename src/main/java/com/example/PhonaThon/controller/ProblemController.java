package com.example.PhonaThon.controller;


import com.example.PhonaThon.Enum.DifficultyLevel;
import com.example.PhonaThon.dto.ProblemRequestDTO;
import com.example.PhonaThon.dto.ProblemResponseDTO;
import com.example.PhonaThon.model.Problem;
import com.example.PhonaThon.service.ProblemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/problems")
public class ProblemController {

    @Autowired
    private ProblemService problemService;


    @PostMapping
    public ResponseEntity<Problem> addProblem(@RequestBody ProblemRequestDTO request) {
        Problem problem = problemService.addProblem(
                request.getId(),
                request.getTitle(),
                request.getDescription(),
                request.getTags(),
                request.getDifficultyLevel(),
                request.getScore()
        );
        return new ResponseEntity<>(problem, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<ProblemResponseDTO>> fetchProblems(
            @RequestParam(required = false) DifficultyLevel difficulty,
            @RequestParam(required = false) String tag,
            @RequestParam(required = false, defaultValue = "score") String sortBy) {

        List<ProblemResponseDTO> problems = problemService.fetchProblems(difficulty, tag, sortBy);
        return ResponseEntity.ok(problems);
    }


    @GetMapping("/{problemId}")
    public ResponseEntity<Problem> getProblemById(@PathVariable String problemId) {
        Problem problem = problemService.getProblemById(problemId);
        return ResponseEntity.ok(problem);
    }


    @PostMapping("/{problemId}/like")
    public ResponseEntity<String> likeProblem(@PathVariable String problemId) {
        problemService.likeProblem(problemId);
        return ResponseEntity.ok("Problem liked successfully");
    }


    @GetMapping("/top-liked")
    public ResponseEntity<List<Problem>> getTopLikedProblems(
            @RequestParam(required = false) String tag,
            @RequestParam(defaultValue = "10") int limit) {

        List<Problem> topLiked = problemService.getTopLikedProblems(tag, limit);
        return ResponseEntity.ok(topLiked);
    }
}