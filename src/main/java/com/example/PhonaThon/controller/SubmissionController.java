package com.example.PhonaThon.controller;

import com.example.PhonaThon.dto.SolveRequestDTO;
import com.example.PhonaThon.dto.SolveResponseDTO;
import com.example.PhonaThon.model.Submission;
import com.example.PhonaThon.service.SubmissionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/submissions")
public class SubmissionController {

    @Autowired
    private SubmissionService submissionService;


    @PostMapping("/solve")
    public ResponseEntity<SolveResponseDTO> solveProblem(@RequestBody SolveRequestDTO request) {
        SolveResponseDTO response = submissionService.solve(
                request.getUserId(),
                request.getProblemId(),
                request.getTimeTaken()
        );
        return ResponseEntity.ok(response);
    }


    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Submission>> fetchSolvedProblems(@PathVariable String userId) {
        List<Submission> submissions = submissionService.fetchSolvedProblems(userId);
        return ResponseEntity.ok(submissions);
    }
}
