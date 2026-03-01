package com.example.scoreboard;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ScoreboardRequirementsTest {

    @Test
    void shouldMatchRequirementsExample() {
        Scoreboard scoreboard = new Scoreboard();
        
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
        
        assertEquals("Uruguay", summary.get(0).homeTeam());
        assertEquals("Italy", summary.get(0).awayTeam());
        assertEquals(6, summary.get(0).homeScore());
        assertEquals(6, summary.get(0).awayScore());
        
        assertEquals("Spain", summary.get(1).homeTeam());
        assertEquals("Brazil", summary.get(1).awayTeam());
        assertEquals(10, summary.get(1).homeScore());
        assertEquals(2, summary.get(1).awayScore());
        
        assertEquals("Mexico", summary.get(2).homeTeam());
        assertEquals("Canada", summary.get(2).awayTeam());
        assertEquals(0, summary.get(2).homeScore());
        assertEquals(5, summary.get(2).awayScore());
        
        assertEquals("Argentina", summary.get(3).homeTeam());
        assertEquals("Australia", summary.get(3).awayTeam());
        assertEquals(3, summary.get(3).homeScore());
        assertEquals(1, summary.get(3).awayScore());
        
        assertEquals("Germany", summary.get(4).homeTeam());
        assertEquals("France", summary.get(4).awayTeam());
        assertEquals(2, summary.get(4).homeScore());
        assertEquals(2, summary.get(4).awayScore());
    }
}
