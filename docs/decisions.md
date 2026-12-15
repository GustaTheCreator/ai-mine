# Decisions
2026-12-15 — Public repo, English docs — the project is open source tooling for modders
2026-12-15 — Scope loaders Fabric, NeoForge, Forge — no existing tool covers Forge
2026-12-15 — Fork denfry/mcpfabric (MIT) instead of starting from scratch — Stonecutter multi-version build and tool contract already exist; only a Forge adapter and more versions are missing
2026-12-15 — Forge node plan: new package dev.mcpfabric.forge + build.forge.gradle + versions/1.21.1-forge, mirroring the NeoForge node — loader code is already isolated per package
