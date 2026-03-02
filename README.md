# World Cup Scoreboard

A small in-memory Java library to track live football matches and show a sorted summary.


## Build & Test

```bash
mvn clean test
```

## Usage

```java
Scoreboard scoreboard = new Scoreboard();

scoreboard.startMatch("Home", "Away");
scoreboard.updateScore("Home", "Away", 2, 1);

var summary = scoreboard.getSummary();
summary.forEach(System.out::println);

scoreboard.finishMatch("Home", "Away");
```

## What it does

- Start a match (starts at 0–0)
- Update score (absolute values)
- Finish a match
- Return matches ordered by:
  - total score (desc)
  - most recent first (for ties)

## Design

- Uses LinkedHashMap to keep insertion order.
- The team pair is used as the key.
- Simple validation. Throws IllegalArgumentException when needed.
- Not thread-safe (kept simple on purpose).

## Trade-offs

- Case-sensitive team names.
- In-memory only.
- No IDs or extra abstractions.
- Designed for clarity over flexibility.
