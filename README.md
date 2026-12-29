# Pulse

Standalone client-side Fabric project for Minecraft Java 1.21.11. This is a new implementation, not a source-code copy of the proprietary/original Pulse Visuals client.

## Implemented foundation
- Fabric client entrypoint.
- Click GUI opens with **Right Shift**.
- Category navigation: Combat, Visuals, Movement, Player, HUD, World, Misc, Optimization.
- Module base class, category enum, and module manager.
- AutoCommand data model: 10 slots, per-slot command/key/enabled flag, JSON persistence, edge-triggered key activation.

## Important status
The click GUI and module framework are an early scaffold. Only a sample module is registered; the original client's full feature set, actual module implementations, settings widgets, and AutoCommand editing screen are not complete. The project has not yet been compiled or runtime-tested.

## Build
Requires JDK 21 and Gradle:
```sh
gradle build
```
Jar output: `build/libs/`.
