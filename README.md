# Badlion Forge Remake (Minecraft 1.8.9)

This repository now contains a starter Forge 1.8.9 mod project and a GitHub Actions build.

## Build

1. Open the **Actions** tab.
2. Select **Build Badlion Forge Mod**.
3. Click **Run workflow**.
4. Open the completed run and download the `BadlionForge-1.8.9-build` artifact.

The artifact is expected to contain:
- `BadlionForgeRemake-1.0.0.jar` — the Forge mod starter.
- `Badlion-Original-Assets-Resource-Pack.zip` — the extracted `assets/minecraft` folder packaged as a Minecraft 1.8.9 resource pack, when the extraction workflow has populated it.

## About the supplied Badlion JAR

The extracted `assets/minecraft` files are packaged separately as a resource pack so they do not overwrite Forge/Minecraft classes or silently replace vanilla resources inside the mod.

The obfuscated `.class` files under `com/` and `net/badlion/` are not blindly copied into the mod. They may depend on the original launcher, native libraries, client internals, and non-Forge startup code. They must be assessed and ported feature by feature. Minecraft classes under `net/minecraft/` must not be bundled into a Forge mod because Forge supplies Minecraft itself.

This starter currently proves the Forge mod project/build pipeline; it does not yet contain the complete Badlion menu, HUD, or modules.
