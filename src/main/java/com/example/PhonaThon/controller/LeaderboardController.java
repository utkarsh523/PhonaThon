package com.example.PhonaThon.controller;

import com.example.PhonaThon.Enum.LeaderboardType;
import com.example.PhonaThon.service.LeaderboardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/leaderboard")
public class LeaderboardController {

    @Autowired
    private LeaderboardService leaderboardService;


    @GetMapping("/users")
    public ResponseEntity<List<?>> getUserLeaderboard(
            @RequestParam(defaultValue = "10") int topN) {

        List<?> leaderboard = leaderboardService.displayLeaderboard(LeaderboardType.USER, topN);
        return ResponseEntity.ok(leaderboard);
    }


    @GetMapping("/departments")
    public ResponseEntity<List<?>> getDepartmentLeaderboard(
            @RequestParam(defaultValue = "5") int topN) {

        List<?> leaderboard = leaderboardService.displayLeaderboard(LeaderboardType.DEPARTMENT, topN);
        return ResponseEntity.ok(leaderboard);
    }


    @GetMapping
    public ResponseEntity<List<?>> getLeaderboard(
            @RequestParam LeaderboardType type,
            @RequestParam(defaultValue = "10") int topN) {

        List<?> leaderboard = leaderboardService.displayLeaderboard(type, topN);
        return ResponseEntity.ok(leaderboard);
    }
}