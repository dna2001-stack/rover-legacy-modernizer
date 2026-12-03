# Disciplined AI Workflow with TDD

This repository demonstrates how AI coding assistants can accelerate legacy modernization **without** sacrificing software quality or developer ownership.

## Core Guardrails
1. **Tests First, Always:** No AI-suggested production code is accepted unless a Characterization Test or Red-Green-Refactor unit test already defines and verifies the expected behavior.
2. **Small Diffs Only:** AI suggestions are applied one tiny increment at a time (`refactor:` commits separated from `feat:` commits per Kent Beck's *Tidy First?*).
3. **Objective Verification:** Every change must pass `.\mvnw.cmd verify` (JUnit 5 + Spotless + JaCoCo) and `.\mvnw.cmd pitest:mutationCoverage` (PITest mutation testing).

## Concrete Cases Where Tests Caught Subtle Edge-Case Bugs

### 1. Negative Modulo Wrapping in Java (`%` vs Euclidean Wrap)
- **The Trap:** When refactoring movement West (`x - 1`) or South (`y - 1`), a naive AI suggestion wrote `(x - 1) % maxX`. In Java, `-1 % 5` evaluates to `-1` (not `4`), placing the rover off-grid!
- **How Our Tests Caught It:** `MarsRoverCharacterizationTest#wrapsAroundAllFourGridEdges` and `normalizesInitialCoordinatesWithinGridBounds` failed immediately until we used Euclidean wrapping: `((value % max) + max) % max`.

### 2. Null Command Guard & Exception Preservation
- **The Trap:** An AI-generated `for (char c : commands.toCharArray())` loop crashes with `NullPointerException` when `execute(null)` is called, subtly changing legacy behavior.
- **How Our Tests Caught It:** `MarsRoverCharacterizationTest#ignoresNullAndEmptyCommandStrings` caught the regression before any commit was made.
