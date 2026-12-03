# Rover Legacy Modernizer

A Software Craftsmanship case study demonstrating how to rescue untested procedural legacy Java code using **Characterization Tests**, **Kent Beck's *Tidy First?***, **OOPS Domain Modeling**, **ADRs**, and **Disciplined AI + TDD Guardrails**.

## Modernization Workflow
1. **Baseline (`main`):** Legacy procedural `MarsRover` with Primitive Obsession and deep `if/else` nesting.
2. **Characterization Suite (`test:`):** Locked down 100% line coverage and 98% PITest mutation score *before* touching production code.
3. **Architecture & AI Guardrails (`docs:`):** Documented design decisions in [ADR 001](docs/adr/001-domain-model.md) and edge-case lessons in [AI Workflow](docs/ai-workflow.md).
4. **Tidy First Refactoring (`refactor:`):** Replaced raw primitives with cohesive `Direction`, `Position`, `Grid`, and `Command` domain types under green tests.

## Running Locally
```powershell
.\mvnw.cmd verify
.\mvnw.cmd pitest:mutationCoverage
```
