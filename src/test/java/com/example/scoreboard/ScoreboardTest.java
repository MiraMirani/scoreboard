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
        assertTrue(scoreboard.getSummary().isEmpty());
    }

    @Test
    void shouldThrowWhenStartingDuplicateMatch() {
        scoreboard.startMatch("Home", "Away");
        assertThrows(IllegalArgumentException.class, () ->
                scoreboard.startMatch("Home", "Away")
        );
    }

    @Test
    void shouldUpdateScore() {
        scoreboard.startMatch("Home", "Away");
        scoreboard.updateScore("Home", "Away", 2, 3);
        Match match = scoreboard.getSummary().get(0);
        assertEquals(2, match.homeScore());
        assertEquals(3, match.awayScore());
    }

    @Test
    void shouldThrowWhenUpdatingNonexistentMatch() {
        assertThrows(IllegalArgumentException.class, () ->
                scoreboard.updateScore("Home", "Away", 1, 1)
        );
    }

    @Test
    void shouldThrowOnNegativeScores() {
        scoreboard.startMatch("Home", "Away");
        assertThrows(IllegalArgumentException.class, () ->
                scoreboard.updateScore("Home", "Away", -1, 0)
        );
        assertThrows(IllegalArgumentException.class, () ->
                scoreboard.updateScore("Home", "Away", 0, -1)
        );
    }

    @Test
    void shouldFinishMatchAndRemoveFromSummary() {
        scoreboard.startMatch("Home", "Away");
        scoreboard.finishMatch("Home", "Away");
        assertTrue(scoreboard.getSummary().isEmpty());
    }

    @Test
    void shouldThrowWhenFinishingNonexistentMatch() {
        assertThrows(IllegalArgumentException.class, () ->
                scoreboard.finishMatch("Home", "Away")
        );
    }

    @Test
    void shouldSortByTotalScoreThenRecency() {
        scoreboard.startMatch("Mexico", "Canada");
        scoreboard.updateScore("Mexico", "Canada", 0, 5);
        
        scoreboard.startMatch("Spain", "Brazil");
        scoreboard.updateScore("Spain", "Brazil", 10, 2);
        
        scoreboard.startMatch("Germany", "France");
        scoreboard.updateScore("Germany", "France", 2, 2);
        
        scoreboard.startMatch("Uruguay", "Italy");
        scoreboard.updateScore("Uruguay", "Italy", 6, 6);
        
        scoreboard.startMatch("Argentina", "Australia");
        scoreboard.updateScore("Argentina", "Australia", 3, 1);
        
        List<Match> summary = scoreboard.getSummary();
        assertEquals(5, summary.size());
        
        // Higher scores first, then recency within ties
        assertEquals(12, summary.get(0).totalScore()); // Uruguay vs Italy
        assertEquals(12, summary.get(1).totalScore()); // Spain vs Brazil
        assertEquals(5, summary.get(2).totalScore());  // Mexico vs Canada
        assertEquals(4, summary.get(3).totalScore());  // Argentina vs australia
        assertEquals(4, summary.get(4).totalScore());  // Germany vs France
    }

    @Test
    void shouldHandleMultipleMatches() {
        scoreboard.startMatch("A", "B");
        scoreboard.startMatch("C", "D");
        scoreboard.startMatch("E", "F");
        
        assertEquals(3, scoreboard.getSummary().size());
    }
}
