# PRD — AI Mine
## Problem
No MCP tool controls a running Minecraft client or server on all three loaders (Fabric, NeoForge, Forge) and across old and new versions. Modders cannot let an AI agent test a mod in a real client.
## Users
Mod developers (first: the author) who want AI agents to run and verify mods in a real, optionally headless, client.
## Goals / Non-goals
- Goals: one MCP tool surface identical on every loader and version; headless and desktop; local and token-authenticated.
- Non-goals: remote/public access, cheating or gameplay automation, server hosting.
## Requirements
1. The mod exposes a local, token-authenticated bridge in the game. TODO: protocol.
2. An MCP server maps tools to the bridge: screen state, widget click, command run, player/world state, screenshot, log read.
3. The same tools work on Fabric, NeoForge and Forge. TODO: per-version support table.
4. A client runs and is testable in mc-docker-test-env.
## Acceptance criteria
- On each supported loader+version, a scripted test opens a world, runs a command and returns a screenshot through MCP.
## Milestones
1. Version matrix and build approach decided.
2. Fabric 1.21.1 slice.
3. NeoForge and Forge 1.21.1.
4. More versions.
## Risks / assumptions
- Per-version Minecraft API churn makes "all versions" costly. TODO: scope.
- Forge has little tooling for 1.21+.
