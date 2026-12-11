# The Library of Three Worlds
### Java EPIC Final Project

A multi-class Java console adventure game. The player enters an ancient library, chooses one of three magical books, and is transported into a different world. Each world has its own creatures, companions, and challenges.

The project demonstrates classes, encapsulation, inheritance, polymorphism, `ArrayList` collections, game state changes, and input validation.

---

## Quick Start

1. **Fork** this repository to your GitHub account.
2. **Clone** your fork to your computer.
3. Open the project in **Eclipse**.
4. Run `Main.java`.
5. Follow the menu in the console.

---

## Game Story

You step inside an ancient library hidden deep within an enchanted kingdom. Three books glow on a pedestal. An old librarian explains that each book contains a different world waiting to be explored.

| Book | Adventure | Challenge |
|------|-----------|-----------|
| 1 | The Forest of Forgotten Creatures | Win over a wolf, an elf, and a dragon by choosing the right approach |
| 2 | The Lost Kingdom | Recruit companions, clear obstacles, and defeat the Shadow Lord |
| 3 | The Mystery of the Hidden Sea | Help a shark, a mermaid, and a turtle to restore balance to the ocean |

Complete all three books to master the library.

---

## How to Play

Main menu:

```
========== MAIN MENU ==========
1. Create Player
2. View Player
3. Recruit Companion
4. View Party
5. Enter the Library
6. View Progress
7. Exit
================================
```

**Suggested first run:**

1. Create a player (option 1).
2. Recruit a Warrior, a Wizard, and an Archer (option 3, three times).
3. Enter the library (option 5) and choose a book.

**Forest and Sea adventures:** Each creature responds to one approach: *Speak calmly*, *Show strength*, or *Offer help*. Read the creature's description for a hint. A wrong choice costs health. You can also ask a companion for help.

**Lost Kingdom adventure:** Each obstacle needs a specific companion role (Warrior, Wizard, or Archer). Sending the wrong one costs health. The Shadow Lord requires enough total party power, so recruit a full team.

**Leveling:** Earn XP and score by completing encounters. You level up every `level × 100` XP, which restores your health. If your health reaches 0, the librarian carries you back and restores some health.

---

## Class Structure

```
Character                 (companions)
 ├ Warrior
 ├ Wizard
 └ Archer

Creature                  (forest creatures)
 ├ Wolf
 ├ Dragon
 ├ Elf
 └ SeaCreature            (underwater creatures)
     ├ Shark
     ├ Mermaid
     └ Turtle

Adventure                 (the three books)
 ├ ForestAdventure
 ├ KingdomAdventure
 └ SeaAdventure
```

Supporting classes:

| Class | Purpose |
|-------|---------|
| `Main` | Entry point of the program |
| `Game` | Main menu, game loop, and the library hub |
| `Player` | Name, level, health, XP, score, and the party list |
| `Mission` | Tracks whether each adventure is completed |
| `Utils` | Input validation and console helpers |

---

## Java Concepts Demonstrated

| Concept | Where it appears |
|---------|------------------|
| Classes and objects | `Player`, `Mission`, `Character`, `Creature`, `Adventure` |
| Encapsulation | Private fields with getters/setters in every class |
| Inheritance | `Warrior`/`Wizard`/`Archer` extend `Character`; `Wolf`/`Dragon`/`Elf` extend `Creature`; `Shark`/`Mermaid`/`Turtle` extend `SeaCreature`, which extends `Creature` |
| Method overriding | `performAction()`, `getRole()`, `interact()`, `getPreferredApproach()`, `startAdventure()` |
| Polymorphism | `ArrayList<Character>` party, `ArrayList<Creature>` encounters, `ArrayList<Adventure>` books |
| Collections | `ArrayList` for the party, adventures, and creatures |
| Game state | Health, XP, level, score, mission completion |
| Input validation | `Utils.readInt()`, `readIntInRange()`, `readNonEmptyString()` |

---

## Repository Structure

```
src/           Java source files
docs/          project documentation and instructions
screenshots/   proof of progress
```

---

## Weekly Branches

| Week | Focus | Branch |
|------|-------|--------|
| Week 1 | Program Structure | `week1-structure` |
| Week 2 | Core Classes | `week2-core-actions` |
| Week 3 | Inheritance and Polymorphism | `week3-collections` |
| Week 4 | Game Logic | `week4-game-logic` |
| Week 5 | Final Build | `week5-final-build` |

Do **not** work directly in `main` until the final merge. Use the branch name your instructor gives for the final week.

---

## Weekly Instructions

- [Week 1 - Deliverable Instructions](docs/week1-deliverables.md)
- [Week 2 - Deliverable Instructions](docs/week2-deliverables.md)
- [Week 3 - Deliverable Instructions](docs/week3-deliverables.md)
- [Week 4 - Deliverable Instructions](docs/week4-deliverables.md)
- [Week 5 - Final Build Instructions](docs/week5-final-build.md)

GitHub workflow help: [docs/github-survival-guide.md](docs/github-survival-guide.md)

---

## Final Submission Checklist

- [ ] Program compiles and runs from `Main.java` without crashing
- [ ] Main menu, player creation, and companion recruiting work
- [ ] Multiple character types stored in an `ArrayList<Character>`
- [ ] Subclass behavior works (polymorphism)
- [ ] Adventures update game state (health, XP, score, missions)
- [ ] Input validation prevents crashes
- [ ] Screenshot saved as `screenshots/final-project.png`
- [ ] At least 3 meaningful commits this week
- [ ] Final code merged into `main`
- [ ] `final-reflection-template.md` completed

### Canvas Submission

```
Repository:
https://github.com/yourusername/java-epic-final-project

Branch:
week5-final-build

Description:
Built The Library of Three Worlds, a three-adventure console game.
Added Character, Creature, and Adventure class hierarchies.
Game uses ArrayLists, polymorphism, and input validation.
```

---

## Commit Expectations

Make at least **3 meaningful commits** per week. Good commit messages explain what changed (see `docs/commit-guide.md`).

Example:
- Added Creature hierarchy with Wolf, Dragon, and Elf
- Implemented KingdomAdventure obstacles using companion roles
- Added input range validation to Utils

---

## Starter Code Notes

Do **not** remove `Main.java` or `Game.java`, rename starter files, or delete the starter structure. The project extends the starter code rather than replacing it.