# AI Mine

An MCP (Model Context Protocol) server and in-game mod that lets AI agents control and observe a running Minecraft: Java Edition client or dedicated server, on **Fabric, NeoForge and Forge**, across **as many Minecraft versions as possible**.

> Status: planning. Nothing is implemented yet.

## Why
Existing tools cover only part of this. [mcpfabric](https://github.com/denfry/mcpfabric) supports Fabric and NeoForge on 1.21.1+ (1.21.1-1.21.11, 26.1-26.3) and has no Forge build or older-version support. AI Mine aims to cover all three loaders and old versions too.

## Goals
- One MCP tool surface, identical on every loader and version: read screen/UI state, click widgets, run commands, read world/player state, take screenshots, read logs.
- Works headless (Xvfb in Docker) and on a normal desktop client.
- Local only, token-authenticated, no remote access by default.

## Planned architecture
- **Mod** (per loader, per version): embeds a small local HTTP/JSON bridge in the game.
- **MCP server** (one, loader-agnostic): translates MCP tool calls to the bridge.
- **Shared core**: the tool contract and the loader-independent logic, with a thin adapter per loader and a version-specific layer for the Minecraft APIs that change.
- **Build**: multi-version, multi-loader Gradle setup (e.g. Stonecutter). To be decided.

## Open questions
- Version range to support and Java per range (8 / 17 / 21 / 25).
- How much of the UI-control layer can be version-independent.
- Licensing.

## Testing
Client tests run in [mc-docker-test-env](https://github.com/GustaTheCreator/mc-docker-test-env).
