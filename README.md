# CART3R Client — Fabric 1.20.1

Starter client-side Fabric project for Minecraft 1.20.1 / Java 17.

## Included
- Right Shift: prints the module status (starter command/menu hook).
- TriggerBot toggle: registered as an unbound key; assign it in Minecraft Controls.
- Hitbox info toggle: records a toggle and reports its state. A custom hitbox-rendering overlay is not implemented in this starter.
- Reach setting: configuration placeholder only. It cannot extend server-authorized attack distance; the server controls reach.

## Build
1. Install JDK 17.
2. Open this folder in IntelliJ IDEA or run `gradle build` with Gradle installed.
3. The mod jar will be in `build/libs/`.
4. Put the jar in the `mods` folder with Fabric Loader and Fabric API for Minecraft 1.20.1.

## Important
Use only in your own worlds or environments where the server owner has explicitly authorized these mechanics. This starter does not include anti-cheat bypasses, packet spoofing, or server-side reach exploits.
