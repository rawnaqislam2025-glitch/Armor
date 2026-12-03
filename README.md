# Infinity Armor — Cosmic Wings Edition

A Minecraft Java 1.16.5 Fabric mod source project featuring four cosmic armor pieces, slot-specific 3D armor overlays, a layered animated wing assembly on the chestplate, and powerful server-side armor abilities.

See [`README_FIRST.txt`](README_FIRST.txt) for setup, build, installation, powers, and limitations.

## Project layout

- `src/main/java/` — Fabric initializers, armor registration, custom models, and mixins.
- `src/main/resources/assets/` — item models, icons, localization, and armor atlases.
- `src/main/resources/infinityarmor.mixins.json` — required mixin configuration.
- `.github/workflows/build.yml` — Java 17 / Gradle CI build that uploads the generated JAR.

## Build

Install JDK 17 and Gradle 7.3.3, then run:

```sh
gradle --no-daemon clean build
```

The result is written to `build/libs/`. The project keeps Java 8 source/target compatibility for the Minecraft 1.16.5 runtime.

Optional art regeneration: `python create_art_assets.py` recreates the included armor atlases and item icons (requires Pillow). This is not needed to build the mod.
