package com.interviewprep.leaderboardservice.service;

import com.interviewprep.leaderboardservice.model.LeaderboardEntry;
import com.interviewprep.leaderboardservice.repository.LeaderboardRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LeaderboardService {
    private final LeaderboardRepository leaderboardRepository;

    public LeaderboardService(LeaderboardRepository leaderboardRepository) {
        this.leaderboardRepository = leaderboardRepository;
    }

    public LeaderboardEntry addEntry(LeaderboardEntry leaderboardEntry) {
        return leaderboardRepository.save(leaderboardEntry);
    }
    public List<LeaderboardEntry> getTop10() {
        return leaderboardRepository.findTop10ByOrderByScoreDesc();
    }
}
