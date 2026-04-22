package com.interviewprep.leaderboardservice.controller;

import com.interviewprep.leaderboardservice.model.LeaderboardEntry;
import com.interviewprep.leaderboardservice.service.LeaderboardService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/leaderboard")
public class LeaderboardController {
    private final LeaderboardService leaderboardService;

    public LeaderboardController(LeaderboardService leaderboardService) {
        this.leaderboardService = leaderboardService;
    }

    @PostMapping("/add")
    public LeaderboardEntry addEntry(LeaderboardEntry leaderboardEntry) {
        return leaderboardService.addEntry(leaderboardEntry);
    }

    @GetMapping("/top10")
    public List<LeaderboardEntry> getTop10() {
        return leaderboardService.getTop10();
    }
}
