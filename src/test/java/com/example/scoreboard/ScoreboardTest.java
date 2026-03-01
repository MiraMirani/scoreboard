package com.example.scoreboard;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ScoreboardTest {

    private Scoreboard scoreboard;

    @BeforeEach
    void setUp() {
        scoreboard = new Scoreboard();
    }

    @Test
    void shouldStartMatchWithZeroScore() {
        scoreboard.startMatch("Home", "Away");
        List<Match> summary = scoreboard.getSummary();
        assertEquals(1, summary.size());
        assertEquals("Home", summary.get(0).homeTeam());
        assertEquals("Away", summary.get(0).awayTeam());
        assertEquals(0, summary.get(0).homeScore());
        assertEquals(0, summary.get(0).awayScore());
    }

    @Test
    void shouldReturnEmptySummaryWhenNoMatches() {
        List<Match> summary = scoreboard.getSummary();
        assertEquals(0, summary.size());
    }

    @Test
    void shouldThrowWhenStartingDuplicateMatch() {
        scoreboard.startMatch("Home", "Away");
        assertThrows(IllegalArgumentException.class, () ->
                scoreboard.startMatch("Home", "Away")
        );
    }

    @Test
    void shouldAllowDifferentMatches() {
        scoreboard.startMatch("Home1", "Away1");
        scoreboard.startMatch("Home2", "Away2");
        List<Match> summary = scoreboard.getSummary();
        assertEquals(2, summary.size());
    }

    @Test
    void shouldUpdateScore() {
        scoreboard.startMatch("Home", "Away");
        scoreboard.updateScore("Home", "Away", 2, 3);
        List<Match> summary = scoreboard.getSummary();
        assertEquals(2, summary.get(0).homeScore());
        assertEquals(3, summary.get(0).awayScore());
    }

    @Test
    void shouldThrowWhenUpdatingNonexistentMatch() {
        assertThrows(IllegalArgumentException.class, () ->
                scoreboard.updateScore("Home", "Away", 1, 1)
        );
    }

    @Test
    void shouldFinishMatch() {
        scoreboard.startMatch("Home", "Away");
        scoreboard.finishMatch("Home", "Away");
        List<Match> summary = scoreboard.getSummary();
        assertEquals(0, summary.size());
    }

    @Test
    void shouldThrowWhenFinishingNonexistentMatch() {
        assertThrows(IllegalArgumentException.class, () ->
                scoreboard.finishMatch("Home", "Away")
        );
    }
}
