# BadlionClientForge

An independent Minecraft 1.8.9 Forge mod project.

## Target environment

- Minecraft: 1.8.9
- Forge: 11.15.1.2318
- Java: 8
- Build system: ForgeGradle 2.1

## Build

Run the build with Gradle 2.14.1 and Java 8:

```bash
gradle --no-daemon clean build
```

The mod JAR is generated in `build/libs/`.

You can also run the **Build and Release** GitHub Actions workflow manually. Pushing a tag beginning with `v` builds the mod and attaches the JAR to a GitHub release.

## Project status

This repository currently contains the clean Forge mod foundation only. It does not yet contain a Badlion menu, modules, HUD, or recovered Badlion assets. Those features need to be ported and integrated individually; the recovered client source is not a drop-in Forge mod.

Original Badlion/Minecraft code and assets remain the property of their respective rights holders. Only add material you are authorized to use.
