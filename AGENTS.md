# AGENTS.md
## Project
MCP server plus in-game mod that lets AI agents control and observe Minecraft: Java Edition on Fabric, NeoForge and Forge, across versions.
## Commands
- Install: JDK 21 (JDK 25 for 26.x); Gradle wrapper
- Run: `./gradlew :1.21.1:runClient`; Forge: `./build-forge.sh runClient` with JAVA_HOME=JDK 21
- Test: `./gradlew :1.21.1:test :1.21.1-neoforge:test`; Forge build: `./build-forge.sh build`   (must pass before a task is done; client tests via https://github.com/GustaTheCreator/mc-docker-test-env)
## Conventions
- Language/stack: TODO (Java for the mod; MCP server language TODO)
- Naming, formatting, dependency rules: follow existing code; TODO
## Boundaries
- Never: commit secrets, edit generated files, add deps without asking
## Pointers
PRD.md (what/why) · ARCHITECTURE.md (how) · DESIGN_SYSTEM.md (UI) · CONTEXT.md (state) · docs/decisions.md (why we chose)
