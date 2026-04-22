package com.interviewprep.leaderboardservice.repository;

import com.interviewprep.leaderboardservice.model.LeaderboardEntry;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LeaderboardRepository extends JpaRepository<LeaderboardEntry, Long> {
    List<LeaderboardEntry> findTop10ByOrderByScoreDesc();
}
