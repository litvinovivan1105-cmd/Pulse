# Pulse

Pulse is a standalone client-side Fabric project for Minecraft Java 1.21.11.

## Current foundation
- Independent Pulse mod entrypoint (not BUSTPVP).
- AutoCommand: 10 configurable slots.
- Each slot stores a command, keyboard key code, and enabled state.
- Commands are saved in `.minecraft/config/pulse-autocommand.json`.
- A command is sent once on the key-down edge, not continuously while held.

## Build
Requires JDK 21 and Gradle.

```sh
gradle build
```

The jar is generated in `build/libs/`.

## Roadmap
The original Pulse Visuals feature set has not been supplied as source code or a verified module list. This repository starts with a clean, independent foundation; visual screens, module categories, settings, keybind UI, configuration management, and build verification remain to be implemented. This is not an exact copy of the original client.
