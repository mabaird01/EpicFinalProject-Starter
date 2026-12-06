# Java EPIC Final Project

A multi-class, console-based Java game. Create a player, build a party of characters, and send them on missions to earn XP, credits, and score.

**Current status:** Week 4 complete (inheritance, polymorphism, and a working mission system).

---

## Quick Start

1. Clone the repository:
   ```
   git clone https://github.com/mabaird01/EpicFinalProject-Starter.git
   ```
2. Open the project in **Eclipse** (see `docs/github-first-time-setup.md`).
3. Run `Main.java` (right-click → **Run As → Java Application**).
4. The game runs in the Eclipse console.

---

## How to Play

1. **Create a Player** (option 1). You start with 50 credits.
2. **Add one or more characters** (option 4): Warrior, Hacker, or Explorer.
3. **Start a mission** (option 7): pick a mission and a character to send.
4. Review the results: health, XP, credits, and score update after every mission.
5. **Rest** injured characters (option 8) for 20 credits, then keep going.
6. Check **View Progress** (option 9) at any time for a full report.

### Main Menu

```
========== MAIN MENU ==========
1.  Create Player
2.  Choose Game Theme
3.  View Player
4.  Add Character
5.  View Characters
6.  Perform Character Action
7.  Start Mission
8.  Rest Character (20 credits)
9.  View Progress
10. Exit
================================
```

---

## Game Systems

### Character Types

| Type | Base Power | Special Ability | Passive Bonus |
|------|-----------|-----------------|---------------|
| Warrior | 10 | `specialAttack()` builds rage | Takes 25% less damage |
| Hacker | 7 | `hackSystem()` counts systems hacked | +10% mission success chance |
| Explorer | 8 | `findArtifact()` discovers artifacts | +5% mission success chance |

All characters start at level 1 with 100 HP.

### Missions

| Mission | Difficulty | Reward |
|---------|-----------|--------|
| Scout the Outskirts | 1 | 40 XP, 30 credits |
| Retrieve the Lost Cache | 2 | 70 XP, 60 credits |
| Assault the Stronghold | 3 | 120 XP, 100 credits |

**Success chance** = 60% + character power + (level × 3) + subclass bonus − (difficulty × 10), limited to between 10% and 95%.

- **Victory:** small amount of damage, full XP and credit rewards, score increases.
- **Failure:** larger damage, and only 25% of the XP as a consolation.
- A character at 0 HP is **knocked out** and cannot go on missions until rested.
- Missions can be replayed, and each mission tracks how many times it has been completed.

### Leveling Up

A character levels up when their XP reaches `level × 100`. Each level gives:

- +1 power
- +10 max health
- a full heal

---

## Project Structure

```
src/
├── Main.java        Entry point
├── Game.java        Game loop, menu, and mission logic
├── Player.java      Player name, theme, score, credits
├── GameMode.java    Enum of available themes
├── Character.java   Parent class (health, XP, level)
├── Warrior.java     Subclass of Character
├── Hacker.java      Subclass of Character
├── Explorer.java    Subclass of Character
├── Mission.java     Mission data, difficulty, and rewards
└── Utils.java       Input validation and console helpers
docs/                Project documentation
screenshots/         Proof of progress
```

### Class Hierarchy

```
Character
 ├ Warrior
 ├ Hacker
 └ Explorer
```

---

## Java Concepts Demonstrated

- **Encapsulation:** private fields with getters and setters in every class
- **Inheritance:** `Warrior`, `Hacker`, and `Explorer` extend `Character`
- **Method overriding:** `performAction()`, `getType()`, `getSummary()`, `getSuccessBonus()`, and `takeDamage()` (Warrior)
- **Polymorphism:** subclass objects are stored in one `ArrayList<Character>`, and the correct behavior runs when `performAction()` or `getSummary()` is called
- **Collections:** `ArrayList<Character>` for the party and `ArrayList<Mission>` for missions
- **Enums:** `GameMode` themes
- **Input validation:** `Utils.readInt()` and `Utils.readNonEmptyString()`, plus range checks on every menu selection
- **Randomness:** `java.util.Random` decides mission outcomes and damage

---

## Development Progress

| Week | Focus | Branch | Status |
|------|-------|--------|--------|
| 1 | Program structure | `week1-structure` | Complete |
| 2 | Core classes | `week2-core-actions` | Complete |
| 3 | Inheritance and polymorphism | `week3-collections` | Complete |
| 4 | Game logic and state | `week4-game-logic` | Complete |
| 5 | Final build | `final-build` | Upcoming |

### Week 3 Highlights
- Added `Warrior`, `Hacker`, and `Explorer` subclasses
- Stored all character types in one `ArrayList<Character>`
- Added menu options to add, view, and act with characters

### Week 4 Highlights
- Added health, XP, and leveling to characters
- Built the mission system with random outcomes
- Added score and credits to the player
- Added resting, a progress report, and stronger input validation

---

## Notes

- `Character` shares its name with `java.lang.Character`. Inside this project, `Character` always means our own class.
- Do not work directly on `main` until the final submission. Use one branch per week.

---

## Git Workflow

```
git checkout -b week4-game-logic
git add .
git commit -m "Describe what you changed"
git push origin week4-game-logic
```

Full instructions are in `docs/github-survival-guide.md`.

---

## Author

Michael Baird
Java Programming Course: Final Project