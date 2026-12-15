#!/bin/bash
# Build the Forge 1.21.1 jar: generate the shared sources with Stonecutter, then run the ForgeGradle
# 6 sub-build (needs Gradle 8, so it cannot be a node of the main build).
# usage: ./build-forge.sh [gradle args, default: build]
set -e
./gradlew :1.21.1-neoforge:stonecutterGenerate :1.21.1-neoforge:stonecutterGenerateClient
cd forge
./gradlew "${@:-build}"
