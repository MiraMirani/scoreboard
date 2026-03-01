package com.example.scoreboard;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class Scoreboard {

    private final Map<String, Match> matches = new LinkedHashMap<>();

    public void startMatch(String homeTeam, String awayTeam) {
        String key = matchKey(homeTeam, awayTeam);
        if (matches.containsKey(key)) {
            throw new IllegalArgumentException("Match already exists");
        }
        Match match = new Match(homeTeam, awayTeam, 0, 0, System.currentTimeMillis());
        matches.put(key, match);
    }

    public List<Match> getSummary() {
        return matches.values().stream()
                .sorted((a, b) -> {
                    int scoreComparison = Integer.compare(b.totalScore(), a.totalScore());
                    if (scoreComparison != 0) {
                        return scoreComparison;
                    }
                    return Long.compare(b.startedAt(), a.startedAt());
                })
                .toList();
    }

    private String matchKey(String homeTeam, String awayTeam) {
        return homeTeam + " vs " + awayTeam;
    }
}
