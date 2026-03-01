package com.example.scoreboard;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ScoreboardOrderingTest {

    private Scoreboard scoreboard;

    @BeforeEach
    void setUp() {
        scoreboard = new Scoreboard();
    }

    @Test
    void shouldSortByTotalScoreDescending() {
        scoreboard.startMatch("Low", "Score");
        scoreboard.updateScore("Low", "Score", 1, 1);
        
        scoreboard.startMatch("High", "Score");
        scoreboard.updateScore("High", "Score", 5, 5);
        
        List<Match> summary = scoreboard.getSummary();
        assertEquals(2, summary.size());
        assertEquals("High", summary.get(0).homeTeam());
        assertEquals(10, summary.get(0).totalScore());
        assertEquals("Low", summary.get(1).homeTeam());
        assertEquals(2, summary.get(1).totalScore());
    }

    @Test
    void shouldOrderByRecencyWhenScoresTie() {
        scoreboard.startMatch("First", "Team");
        scoreboard.updateScore("First", "Team", 2, 1);
        
        scoreboard.startMatch("Second", "Team");
        scoreboard.updateScore("Second", "Team", 1, 2);
        
        List<Match> summary = scoreboard.getSummary();
        assertEquals(2, summary.size());
        assertEquals("Second", summary.get(0).homeTeam());
        assertEquals("First", summary.get(1).homeTeam());
    }

    @Test
    void shouldHandleComplexOrdering() {
        scoreboard.startMatch("A", "B");
        scoreboard.updateScore("A", "B", 2, 2);
        
        scoreboard.startMatch("C", "D");
        scoreboard.updateScore("C", "D", 3, 3);
        
        scoreboard.startMatch("E", "F");
        
        List<Match> summary = scoreboard.getSummary();
        assertEquals("C", summary.get(0).homeTeam());
        assertEquals(6, summary.get(0).totalScore());
        assertEquals("A", summary.get(1).homeTeam());
        assertEquals(4, summary.get(1).totalScore());
        assertEquals("E", summary.get(2).homeTeam());
        assertEquals(0, summary.get(2).totalScore());
    }

    @Test
    void shouldMaintainRecencyOrderForZeroTotal() {
        scoreboard.startMatch("First", "A");
        scoreboard.startMatch("Second", "B");
        
        List<Match> summary = scoreboard.getSummary();
        assertEquals("Second", summary.get(0).homeTeam());
        assertEquals("First", summary.get(1).homeTeam());
    }
}
