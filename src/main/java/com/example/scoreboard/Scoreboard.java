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
        if (!matches.containsKey(key)) {
            throw new IllegalArgumentException("Match not found");
        }
        Match existingMatch = matches.get(key);
        Match updatedMatch = new Match(homeTeam, awayTeam, homeScore, awayScore, existingMatch.startedAt(), existingMatch.insertionOrder());
        matches.put(key, updatedMatch);
    }

    public void finishMatch(String homeTeam, String awayTeam) {
        String key = matchKey(homeTeam, awayTeam);
        if (!matches.containsKey(key)) {
            throw new IllegalArgumentException("Match not found");
        }
        matches.remove(key);
    }

    public List<Match> getSummary() {
        return matches.values().stream()
                .sorted((a, b) -> {
                    int scoreComparison = Integer.compare(b.totalScore(), a.totalScore());
                    if (scoreComparison != 0) {
                        return scoreComparison;
                    }
                    return Long.compare(b.insertionOrder(), a.insertionOrder());
                })
                .toList();
    }

    private String matchKey(String homeTeam, String awayTeam) {
        return homeTeam + " vs " + awayTeam;
    }
}
