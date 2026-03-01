package com.example.scoreboard;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MatchTest {

    @Test
    void shouldCreateMatchWithValidTeams() {
        Match match = new Match("Home", "Away", 0, 0, System.currentTimeMillis());
        assertEquals("Home", match.homeTeam());
        assertEquals("Away", match.awayTeam());
        assertEquals(0, match.homeScore());
        assertEquals(0, match.awayScore());
    }

    @Test
    void shouldThrowOnEmptyHomeTeam() {
        assertThrows(IllegalArgumentException.class, () ->
                new Match("", "Away", 0, 0, System.currentTimeMillis())
        );
    }

    @Test
    void shouldThrowOnEmptyAwayTeam() {
        assertThrows(IllegalArgumentException.class, () ->
                new Match("Home", "", 0, 0, System.currentTimeMillis())
        );
    }

    @Test
    void shouldThrowWhenTeamsAreTheSame() {
        assertThrows(IllegalArgumentException.class, () ->
                new Match("SameTeam", "SameTeam", 0, 0, System.currentTimeMillis())
        );
    }

    @Test
    void shouldThrowOnNegativeHomeScore() {
        assertThrows(IllegalArgumentException.class, () ->
                new Match("Home", "Away", -1, 0, System.currentTimeMillis())
        );
    }

    @Test
    void shouldThrowOnNegativeAwayScore() {
        assertThrows(IllegalArgumentException.class, () ->
                new Match("Home", "Away", 0, -1, System.currentTimeMillis())
        );
    }

    @Test
    void shouldCalculateTotalScore() {
        Match match = new Match("Home", "Away", 3, 5, System.currentTimeMillis());
        assertEquals(8, match.totalScore());
    }
}
