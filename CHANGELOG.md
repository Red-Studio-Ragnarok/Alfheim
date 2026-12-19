# Changelog

All notable changes to this project will be documented in this file.

The format is based on [Keep a Changelog](https://keepachangelog.com),
and this project adheres to [Ragnarök Versioning](https://github.com/Red-Studio-Ragnarok/Commons/blob/main/Ragnar%C3%B6k%20Versioning%20Convention.md).

## [Unreleased](https://github.com/Red-Studio-Ragnarok/Alfheim/compare/1.7..main)

### Changed

- Now requires MixinBooter 12.8 and up

### Internal

- Dependency requirements are now automatically updated by Gradle
- Updated dependencies:
    - Updated to [MixinBooter](https://www.curseforge.com/minecraft/mc-mods/mixin-booter) 12.8

## [1.7](https://github.com/Red-Studio-Ragnarok/Alfheim/compare/1.6..1.7) - 2026-12-18

### Added

- Full compatibility with [Fluidlogged-API](https://github.com/jbredwards/Fluidlogged-API)

### Changed

- Now requires MixinBooter 12.7 and up
- Now requires Red Core 7.1 and up
- `CAPTURE_FAILEXCEPTION` -> `CAPTURE_FAILHARD` in `BlockMixin` making the Mixin thinner and actually fail at compilation
- Stopped deduplicating the queues, costed way more than it saved, this should mean a lot of things are faster
- Switched to non deprecated `BlockState#isFullCube`

### Fixed

- Fixed lighting issues with stairs [#13](https://github.com/Red-Studio-Ragnarok/Alfheim/issues/13) [#116](https://github.com/Red-Studio-Ragnarok/Alfheim/issues/116)
- Fixed lighting issues with slabs [#116](https://github.com/Red-Studio-Ragnarok/Alfheim/issues/116)

### Internal


- Updated `gradle.properties` to enable configuration cache and make use of compact object headers (also stopped using ZGC)
- Added `gradlew`, and `gradle.bat` to `idea` excluded dirs
- Switched to `IMixinConnector` for mixin loading and blocking
- Move to non deprecated clamp from Red Core
- Updated dependencies:
    - Updated to [gradle-buildconfig-plugin](https://github.com/gmazzo/gradle-buildconfig-plugin) 6.1.2
    - Updated to [gradle-idea-ext-plugin](https://github.com/JetBrains/gradle-idea-ext-plugin) 1.4.1
    - Updated to [io.freefair.lombok](https://plugins.gradle.org/plugin/io.freefair.lombok) 9.8.3
    - Updated to [RetroFuturaGradle](https://github.com/GTNewHorizons/RetroFuturaGradle) 2.0.6
    - Updated to [MixinBooter](https://www.curseforge.com/minecraft/mc-mods/mixin-booter) 12.7
    - Updated to [Red Core](https://www.curseforge.com/minecraft/mc-mods/red-core) 0.7.1
    - Updated to [Gradle](https://gradle.org) 9.9.4

## [1.6](https://github.com/Red-Studio-Ragnarok/Alfheim/compare/1.5..1.6) - 2025-06-23

### Added

- Alfheim will now attempt to hijack the mixins of Phosphor/Hesperus if it is installed and log a warning

### Changed

- Now requires MixinBooter 10.6 and up
- Changed the URL in the mod menu to point to GitHub instead of CurseForge
- World's lighting engines are now lazily initialized

### Fixed

- Fixed compatibility with Celeritas (In [#112](https://github.com/Red-Studio-Ragnarok/Alfheim/pull/112) by [Karnatour](https://github.com/Karnatour))

### Internal

- Removed the `comformVisibility` overwrite in `mixins.alfheim.json` as it is no longer required with MixinBooter 9.4 and above
- Only generate sources jar for releases
- Switched from Javadoc to Markdowndoc
- Now uses tab indentation rather than spaces (This is an experiment that will continue to pop up on other Red Studio projects if everything goes well)
- Update to use Gradle best practices
- Remove `@version` tag from classes
- Updated dependencies:
    - Updated to [gradle-buildconfig-plugin](https://github.com/gmazzo/gradle-buildconfig-plugin) 5.6.6
    - Updated to [gradle-idea-ext-plugin](https://github.com/JetBrains/gradle-idea-ext-plugin) 1.1.10
    - Updated to [io.freefair.lombok](https://plugins.gradle.org/plugin/io.freefair.lombok) 8.14
    - Updated to [RetroFuturaGradle](https://github.com/GTNewHorizons/RetroFuturaGradle) 1.4.5
    - Updated to [foojay-resolver](https://github.com/gradle/foojay-toolchains) 1.0.0
    - Updated to [MixinBooter](https://www.curseforge.com/minecraft/mc-mods/mixin-booter) 10.6
    - Updated to [Gradle](https://gradle.org) 8.14.2

## [1.5](https://github.com/Red-Studio-Ragnarok/Alfheim/compare/1.4...1.5) - 2025-02-11

### Changed

- `DeduplicatedLongQueue` now creates a new deduplication set instead of clearing it
- Improved client light processing performance by using a `DeduplicatedLongQueue` instead of a `Set` of `BlockPos` objects
- Updated dependencies:
    - Requires Red Core 0.6 and up

### Fixed

- Fixed client lighting not updating past render chunk boundaries [#40](https://github.com/Red-Studio-Ragnarok/Alfheim/issues/40)

### Internal

- Updated to [org.jetbrains.gradle.plugin.idea-ext](https://github.com/JetBrains/gradle-idea-ext-plugin) 1.1.9
- Updated to [MixinBooter](https://github.com/CleanroomMC/MixinBooter) 10.2
- Updated to [gradle-buildconfig-plugin](https://github.com/gmazzo/gradle-buildconfig-plugin) 5.5.1
- Updated to [io.freefair.lombok](https://plugins.gradle.org/plugin/io.freefair.lombok) 8.11
- Updated to [foojay-resolver](https://github.com/gradle/foojay-toolchains) 0.9.0
- Updated to [RetroFuturaGradle](https://github.com/GTNewHorizons/RetroFuturaGradle) 1.4.2
- Reworked buildscript
- Updated [Red Core](https://www.curseforge.com/minecraft/mc-mods/red-core) dependency to 0.6

## [1.4](https://github.com/Red-Studio-Ragnarok/Alfheim/compare/1.3...1.4) - 2024-08-21

### Changed

- Overwrites now do not enforce the scope of methods to prevent crashes, using `conformVisibility` option instead
- Updated dependencies:
    - Requires MixinBooter 8.8 and up
- Simplified Cubic Chunks detection logic

### Fixed

- Fixed version checking
- Fixed Alfheim not loading on dedicated servers

### Removed

- Removed line asking to report a threading issue which is caused by other mods

### Internal

- Updated to [gradle-buildconfig-plugin](https://github.com/gmazzo/gradle-buildconfig-plugin) 5.4.0
- Updated to [io.freefair.lombok](https://plugins.gradle.org/plugin/io.freefair.lombok) 8.7.1
- Remade the build script
- Switched to the new standard `gradle.properties`
- Updated to [Gradle](https://gradle.org) 8.8
- Updated to [RetroFuturaGradle](https://github.com/GTNewHorizons/RetroFuturaGradle) 1.4.1
- Updated to [MixinBooter](https://github.com/CleanroomMC/MixinBooter) 9.0
- Set a minimum Gradle Daemon JVM version requirement
- General cleanup

## [1.3](https://github.com/Red-Studio-Ragnarok/Alfheim/compare/1.2...1.3) - 2024-03-28

### Changed

- Queues are now deduplicated, meaning that the lighting engine won't update a position multiple times in a row, improving performance

### Fixed

- Fixed compatibility with Vintagium (Thanks to [Asek3](https://github.com/Asek3) in [#41](https://github.com/Red-Studio-Ragnarok/Alfheim/pull/41))
- Fixed `ArrayIndexOutOfBoundsException` crashes

### Internal

- Cleaned up the buildscript
- Now uses the Red Studio maven for Red Core
- Updated [RetroFuturaGradle](https://github.com/GTNewHorizons/RetroFuturaGradle) to version 1.3.34
- Updated [foojay-resolver](https://github.com/gradle/foojay-toolchains) to version 0.8.0
- Updated [io.freefair.lombok](https://plugins.gradle.org/plugin/io.freefair.lombok) to version 8.6
- Updated [org.jetbrains.gradle.plugin.idea-ext](https://plugins.gradle.org/plugin/org.jetbrains.gradle.plugin.idea-ext) to version 1.1.8

## [1.2](https://github.com/Red-Studio-Ragnarok/Alfheim/compare/1.1.1...1.2) - 2023-12-11

### Changed

- Stopped using `PooledLongQueue` using `LongArrayFIFOQueue` instead, should be more optimized (faster & lighter lighting updates)
- Skip spreading light neighbor checks early if the current light is lower than the neighbor light
- Made minor changes to clamping (Shouldn't cause a difference)

### Internal

- Updated RFG
- Updated Gradle
- Fixed the names of the arrays of queues
- Cleaned up `LightingEngine`

## [1.1.1](https://github.com/Red-Studio-Ragnarok/Alfheim/compare/1.1...1.1.1) - 2023-11-19

### Fixed

- Fixed log spam

## [1.1](https://github.com/Red-Studio-Ragnarok/Alfheim/compare/1.0.2...1.1) - 2023-11-18

#### Now depends on Red Core 0.5
#### Now depends on MixinBooter 8.6

### Changed

- Lighting engine will now schedule updates no matter if that chunk is loaded, which is different from vanilla but potentially fix areas lighting being weird when going far away
- Made the logic for capping the client updates per frame dumber which should fix performance drops on lower end hardware (Fixes [#20](https://github.com/Red-Studio-Ragnarok/Alfheim/issues/20))
- Made all head-cancels overwrite instead
- All overwrites now make the scope of the overwritten methods `public` to prevent access level conflicts at runtime
- Updated the in game description to the new short description
- Updated to Red Core 0.5

### Fixed

- Fixed a crash at start on Mohist (Probably any Bukkit implementation)
- Fixed skins not working with Alfheim paired with some other mod (we don't know which)
- Fixed unescaped unicode characters in the description

### Internal

- Switched to [CurseUpdate](https://forge.curseupdate.com/) for update checking
- Switched to [gradle-buildconfig-plugin](https://github.com/gmazzo/gradle-buildconfig-plugin) entirely for project constants
- Switched to Gradle Kotlin DSL
- Switched to Adoptium
- Moved logo to the root of the resources module
- General cleanup
- General typo fixing
- Added missing since tags
- Deprecated `PooledLongQueue`

### Removed

- Removed access transformed as overwrites can already do the job on their own

## [1.0.2](https://github.com/Red-Studio-Ragnarok/Alfheim/compare/1.0.1...1.0.2) - 2023-09-12

### Fixed

- Fixed crash on world load with Nothirium
- Fixed crashes on dedicated servers

### Internal

- Reorganized `ChunkMixin`
- Cleaned up `ChunkMixin`

## [1.0.1](https://github.com/Red-Studio-Ragnarok/Alfheim/compare/1.0...1.0.1) - 2023-09-08

### Fixed

- Fixed crash on launch with certain mods (Fluidlogged API, CodeChickenLib, FunkyLocomotion and more)

## [1.0](https://github.com/Red-Studio-Ragnarok/Alfheim/tree/1.0) - 2023-09-06

Initial Release