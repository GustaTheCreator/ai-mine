# Decisions
2026-12-15 — Public repo, English docs — the project is open source tooling for modders
2026-12-15 — Scope loaders Fabric, NeoForge, Forge — no existing tool covers Forge
2026-12-15 — Fork denfry/mcpfabric (MIT) instead of starting from scratch — Stonecutter multi-version build and tool contract already exist; only a Forge adapter and more versions are missing
2026-12-15 — Forge node plan: new package dev.mcpfabric.forge + build.forge.gradle + versions/1.21.1-forge, mirroring the NeoForge node — loader code is already isolated per package
2026-12-15 � Forge builds as a separate Gradle 8.12 sub-build (forge/) fed by the NeoForge 1.21.1 node's generated sources � ForgeGradle 6 (needed for Forge 1.21.1) does not run on the main build's Gradle 9 and ModDevGradle legacy supports Forge only up to 1.20.1
2026-12-15 — releases are cut by hand with gh (v/neoforge-v/forge-v tags, jars only, no sources) and the tag workflows Release and Publish MCP server are disabled — no MODRINTH_TOKEN/npm token, and release.yml has no Forge path
