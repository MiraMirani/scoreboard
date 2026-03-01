package com.example.scoreboard;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class Scoreboard {

    private final Map<String, Match> matches = new LinkedHashMap<>();
    private long insertionCounter = 0;

    public void startMatch(String homeTeam, String awayTeam) {
        String key = matchKey(homeTeam, awayTeam);
        if (matches.containsKey(key)) {
            throw new IllegalArgumentException("Match already exists");
        }
        Match match = new Match(homeTeam, awayTeam, 0, 0, System.currentTimeMillis(), insertionCounter++);
        matches.put(key, match);
    }

    public void updateScore(String homeTeam, String awayTeam, int homeScore, int awayScore) {
        String key = matchKey(homeTeam, awayTeam);
        Match existing = getMatchOrThrow(key);
        Match updated = new Match(homeTeam, awayTeam, homeScore, awayScore, existing.startedAt(), existing.insertionOrder());
        matches.put(key, updated);
    }

    public void finishMatch(String homeTeam, String awayTeam) {
        String key = matchKey(homeTeam, awayTeam);
        getMatchOrThrow(key);
        matches.remove(key);
    }

    public List<Match> getSummary() {
        return matches.values().stream()
                .sorted((a, b) -> {
                    // Sort by total score descending, then by insertion order
                    int cmp = Integer.compare(b.totalScore(), a.totalScore());
                    return cmp != 0 ? cmp : Long.compare(b.insertionOrder(), a.insertionOrder());
                })
                .toList();
    }

    private Match getMatchOrThrow(String key) {
        if (!matches.containsKey(key)) {
            throw new IllegalArgumentException("Match not found");
        }
        return matches.get(key);
    }

    private String matchKey(String homeTeam, String awayTeam) {
        return homeTeam + " vs " + awayTeam;
    }
}
