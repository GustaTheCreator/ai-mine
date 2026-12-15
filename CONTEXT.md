# Context
Updated: 2026-12-15
## Goal now
Forge 1.21.1 adapter DONE and verified (2026-12-15). NeoForge 1.21.1 verified in Docker (client, world, command; peak 1.92 GiB). Support matrix: issue #17. Next: more Forge versions, then older Minecraft versions.

Old goal: Decide scope (versions, loaders) and prove the smallest end-to-end slice: one loader, one version, MCP tool `screen.get` and `command.run` against a real client.
## Status (done / in progress / blocked)
- Done: repo and planning README.
- In progress: PRD, architecture, version matrix.
## Forge findings (2026-12-15)
- Repo is a fork of mcpfabric; repo Gradle is 9.9.3. ModDevGradle legacy supports Forge only up to 1.20.1, so it cannot build Forge 1.21.1.
- ForgeGradle 7 needs Gradle >= 9.3 (compatible). TODO verify: which Minecraft versions FG7 supports, and whether Forge 1.21.1 needs FG6 (Gradle 8.x) instead.
- Hardcoded two-loader lists to generalise first: gradle/common.gradle:6,14; stonecutter.gradle:30 (a -forge node would be silently treated as fabric); .github/workflows/release.yml; gradle/modrinth.gradle:46.
- Files to add: build.forge.gradle, versions/1.21.1-forge/gradle.properties, META-INF/mods.toml, dev.mcpfabric.forge.{ForgeEntrypoint,ForgePlatform}, dev.mcpfabric.client.forge.ForgeClientEntrypoint.

## Forge result (2026-12-15)
- ModDevGradle legacy is not usable (Forge <=1.20.1 only). Forge 1.21.1 builds with ForgeGradle 6.0.54 on Gradle 8.12.1 in `forge/`, sources = NeoForge 1.21.1 node's Stonecutter output + `forge/src`. No reobf step on 1.21.1 (official mappings at runtime).
- Docker test: Forge 1.21.1 client started, world created over the bridge, `say` ran, peak 3.22 GiB. A missing `pack.mcmeta` made Forge show a loading warning screen: now included.
- Not done: Forge CI/release, tests of the Forge jar on a dedicated server, other Forge versions.

## Next steps
1. Version matrix: which Minecraft versions, which Java, which loader per range.
2. Pick the multi-version build approach.
3. Vertical slice on Fabric 1.21.1, tested in mc-docker-test-env.
## Open questions
- Version range and licence.
- Whether to build on or alongside denfry/mcpfabric.
## Gotchas
- mcpfabric covers only Fabric and NeoForge, 1.21.1-1.21.11 and 26.1-26.3. No Forge build, nothing older.
- Minecraft 26.x needs Java 25; 1.18-1.20.x Java 17; 1.13-1.16.5 Java 8.
