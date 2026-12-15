# Architecture
## Overview
A mod per loader and version embeds a local HTTP/JSON bridge in the game. One loader-agnostic MCP server translates MCP tool calls into bridge calls. A shared core holds the tool contract and loader-independent logic.
## Components and responsibilities
- Core: tool contract, auth, request handling. TODO
- Loader adapters: Fabric, NeoForge, Forge. TODO
- Version layer: Minecraft APIs that change per version. TODO
- MCP server: stdio MCP to bridge. TODO
## Data model / storage
Stateless; token in the game config dir.
## Key flows
Agent -> MCP tool -> MCP server -> HTTP bridge -> game thread -> result.
## External services / integrations
None. Prior art: https://github.com/denfry/mcpfabric
## Constraints and trade-offs
See docs/decisions.md.
## Directory layout
TODO (decided with the build approach)
