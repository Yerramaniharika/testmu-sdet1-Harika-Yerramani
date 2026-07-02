# TestMu SDET1 Project

This project is scaffolded to follow the requested structure for Selenium/TestNG automation with AI-assisted test generation.

## Structure
- src/test/java/tests: test classes
- src/test/java/pages: page object classes
- src/test/java/ai: AI helper classes and listeners
- src/test/java/utils: utility classes
- src/test/resources: TestNG configuration
- generated-cases: raw AI-generated cases
- reports: runtime failure reports

# TestMu SDET-1 Submission

## Stack
Selenium + Java + TestNG + Maven, with a Claude-powered Failure Explainer.

## How to run
1. `export ANTHROPIC_API_KEY="your-key"`
2. `mvn test`
3. View results: `target/surefire-reports/` for TestNG output,
   `reports/failure-report.md` for AI-generated failure explanations

## What I'd build next with more time
- Self-healing locators (LLM suggests a new selector when an element isn't found)
- Flaky test classification across multiple CI runs
- CI pipeline (GitHub Actions) running the suite on every push
