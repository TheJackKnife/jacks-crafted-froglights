# Jack's Crafted Froglights

A Fabric mod for Minecraft 26.3 (Java 25). Craft froglights from glowstone and dye, plus eight new froglight colours.

Glowstone in the centre of a crafting table, one dye on each side (top, bottom, left, right):

| Dye | Makes | Block id |
|---|---|---|
| yellow_dye | Ochre Froglight | `minecraft:ochre_froglight` |
| green_dye | Verdant Froglight | `minecraft:verdant_froglight` |
| white_dye | Pearlescent Froglight | `minecraft:pearlescent_froglight` |
| red_dye | Crimson Froglight | `craftedfroglights:red_froglight` |
| orange_dye | Ember Froglight | `craftedfroglights:ember_froglight` |
| lime_dye | Glow Froglight | `craftedfroglights:glow_froglight` |
| cyan_dye | Teal Froglight | `craftedfroglights:teal_froglight` |
| light_blue_dye | Frost Froglight | `craftedfroglights:frost_froglight` |
| blue_dye | Azure Froglight | `craftedfroglights:blue_froglight` |
| purple_dye | Violet Froglight | `craftedfroglights:violet_froglight` |
| magenta_dye | Orchid Froglight | `craftedfroglights:orchid_froglight` |

Never change the mod id `craftedfroglights` or any block id. `blue_froglight` and `red_froglight` are Azure and Crimson on purpose: renaming the ids would remove those blocks from existing worlds.

## Layout

- `src/main/java/jack/craftedfroglights/CraftedFroglights.java`: the only class (`ModInitializer`).
- `src/main/resources/`: `fabric.mod.json`, `assets/`, `data/`.
- Gradle project using Fabric Loom (`net.fabricmc.fabric-loom` 1.19.7, Gradle 9.8.2 wrapper, Minecraft 26.3 unobfuscated, Fabric Loader 0.20.1, Fabric API 0.170.0+26.3).

## Building

`./gradlew build` with JDK 25 (`gradlew.bat build` on Windows). The jar is `build/libs/JacksCraftedFroglights-<version>-26.3.jar`.
For a new version, bump `"version"` in `src/main/resources/fabric.mod.json` and `mod_version` in `gradle.properties` together (version scheme `YYYY.MM.DD`, then `.2`, `.3`… for more builds on the same day).

## Where this source came from

This repo was recovered on 2026-12-18 from the only surviving copy of the 2026.12.02 build,
`JacksCraftedFroglights-2026.12.02-26.3.jar` (37,374 bytes, SHA-256 `7907c83567eb5ee67b866114f623020da819df9a8ca157401451d9f8e9c38ad8`). No earlier source tree survived.

- **Extracted unchanged:** everything in `src/main/resources/` (`fabric.mod.json` and all 81 asset and data files) is byte-for-byte the jar's content. `.gitattributes` marks these files `-text` so Git never changes their line endings.
- **Reconstructed:** `CraftedFroglights.java`, written from the class's bytecode. Compiled with `javac --release 25` (JDK 25) against Minecraft 26.3, Fabric Loader 0.20.1 and Fabric API 0.170.0+26.3, it produces a class file byte-identical to the one in the jar (SHA-256 `4fef9e5e7901b91ea1e57e6d5af9f25c98b590c51532a0e0790614297ab3328c`), including line numbers. `./gradlew compileJava` produces the same identical class. Comments and whitespace cannot be recovered from bytecode; the one comment in `onInitialize` is new.
- **New:** the Gradle/Loom files, `README.md` and `.gitattributes`. The old builds were made by hand, not with Gradle. A Loom-built jar will add a `META-INF/MANIFEST.MF` (the 2026.12.02 jar has none); the class and resources inside are the same.
