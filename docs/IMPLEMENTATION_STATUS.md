# Implementation status

This repository currently contains the Forge 1.8.9 project scaffold and menu Java source.

**Important:** the original Lunar resource archive is not yet committed under `src/main/resources/assets/lunar/`. The menu source expects that exact resource namespace and will not display its Lunar artwork until those files are added. The source archive is available in the conversation output as `LunarForge-1.8.9-Source.zip`.

The cosmetics, skin changer, and replay toolbar entries are informational placeholders; they do not implement Lunar's online services or ReplayMod. The music control currently changes its icon state only. This is a Forge-side reconstruction, not the original compiled Lunar Client menu.

Build target: Minecraft Forge 1.8.9, Forge 11.15.1.2318, Java 8, Gradle 2.14.1. No successful build has been verified yet.
