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
                .sorted(this::compareMatches)
                .toList();
    }

    private int compareMatches(Match a, Match b) {
        int byScore = Integer.compare(b.totalScore(), a.totalScore());
        if (byScore != 0) {
            return byScore;
        }
        return Long.compare(b.insertionOrder(), a.insertionOrder());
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
