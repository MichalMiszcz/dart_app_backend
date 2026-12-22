# Dart Score Counter: Learning Plan

**Goal:** learn Java and Vue.js by building a dart score counter with a game configuration screen and a point counter.

**Main idea:** the scoring rules live in the backend. Vue only displays the state and sends throws.

Commit after each working step. Tick the boxes as you go.

## Setup

- [x] Spring Boot project with Java 25
- [ ] Run `git init` and make the first commit
- [ ] Install Node.js LTS (needed from step 4)

## Step 1: Scoring for one player, one leg

*Learn: classes, records, enums, exceptions, JUnit tests*

- [ ] Create the package `com.example.dartappbackend.game`
- [ ] Add the `GameConfig` record: `numberOfPlayers`, `startingScore`, `legsToWinSet`, `setsToWinMatch`
- [ ] Write `PlayerScore` with `getRemaining()` and `submitTurn(int points)`
- [ ] Write one test per rule:
  - [ ] A normal turn subtracts the points (501 - 60 = 441)
  - [ ] Going below 0 is a bust, so the score stays as it was
  - [ ] Exactly 0 wins the leg
  - [ ] Below 0 or above 180 throws `IllegalArgumentException`

Run the tests with the green arrow in IntelliJ, or `.\mvnw.cmd test`.

## Step 2: Full match

*Learn: collections, splitting up responsibilities*

- [ ] Several players taking turns
- [ ] Winning a leg resets the scores and starts the next leg
- [ ] Winning enough legs wins a set
- [ ] Winning enough sets wins the match
- [ ] The starting player changes each leg
- [ ] Tests for all of the above

## Step 3: REST API

*Learn: Spring controllers, services, JSON, validation*

- [ ] Keep games in memory in a `Map`
- [ ] `POST /api/games` creates a game from the settings
- [ ] `GET /api/games/{id}` returns the current state
- [ ] `POST /api/games/{id}/turns` submits a turn
- [ ] Validate input and return clear errors
- [ ] Tests for the endpoints

## Step 4: Vue frontend

*Learn: components, `ref`/`computed`, `v-model`, `fetch`, routing*

- [ ] Create `dart-app-frontend` in a separate folder with `npm create vue@latest`
- [ ] Connect it to the backend (dev server proxy or CORS)
- [ ] Game configuration form
- [ ] Point counter: scores, current player, turn input
- [ ] Show busts, legs, sets and the winner

## Step 5: Extras

*Learn: Spring Data JPA, SQL*

- [ ] Save games in a database
- [ ] Undo the last turn
- [ ] Statistics, such as the three-dart average
- [ ] Enter individual darts and support double-out

## Decisions

- The first version takes the total of a three-dart turn (e.g. 60), not individual darts.
- Double-out waits until step 5, because checking it needs individual darts.

## Notes

Write down things you learned or want to look up later.
