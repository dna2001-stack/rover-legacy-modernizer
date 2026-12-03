# ADR 001: Replace Procedural Primitives with Cohesive Domain Types

- **Status:** Accepted
- **Date:** 2026-12-03
- **Context:** The legacy `MarsRover` class stored `int x`, `int y`, `char dir`, `int maxX`, and `int maxY` as raw primitives and handled all command parsing, rotation, movement, and grid wrapping inside a single deeply nested `execute(String)` method.

## Decision
We will refactor `MarsRover` using **Tidy First** incremental steps into small, immutable domain types:
1. **`Direction` (`enum`):** Encapsulates `NORTH`, `EAST`, `SOUTH`, `WEST`, their step deltas `(dx, dy)`, and `turnLeft()` / `turnRight()` transitions—eliminating repeated `if (dir == 'N')` chains.
2. **`Position` (`record`):** Immutable `(x, y)` value object with `translate(int dx, int dy)` so coordinate math has no hidden side effects.
3. **`Grid` (`record`):** Encapsulates `width` and `height` validation plus Euclidean coordinate wrapping `wrap(Position)`.
4. **`Command` (`enum`):** Parses `'L'`, `'R'`, `'M'` safely and throws `IllegalArgumentException` on unknown commands.

## Consequences
- **Positive:** `MarsRover.execute()` becomes flat, readable, and easy to extend (e.g., adding a `'B'` backward command or obstacle detection later requires touching only one focused class).
- **Trade-off:** Slightly more files than a single procedural class, which is worthwhile because every domain rule is self-documenting and independently testable.
