package com.example.scoreboard;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ScoreboardValidationTest {

    private Scoreboard scoreboard;

    @BeforeEach
    void setUp() {
        scoreboard = new Scoreboard();
    }

    @Test
    void shouldThrowOnNegativeHomeScore() {
        scoreboard.startMatch("Home", "Away");
        assertThrows(IllegalArgumentException.class, () ->
                scoreboard.updateScore("Home", "Away", -1, 0)
        );
    }

    @Test
    void shouldThrowOnNegativeAwayScore() {
        scoreboard.startMatch("Home", "Away");
        assertThrows(IllegalArgumentException.class, () ->
                scoreboard.updateScore("Home", "Away", 0, -1)
        );
    }
}
