# Context
Updated: 2026-12-15
## Goal now
Decide scope (versions, loaders) and prove the smallest end-to-end slice: one loader, one version, MCP tool `screen.get` and `command.run` against a real client.
## Status (done / in progress / blocked)
- Done: repo and planning README.
- In progress: PRD, architecture, version matrix.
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
