# AvocadoClient

Client-side Fabric mod prototype for Minecraft 1.21.11.

## Current features
- Right Alt opens/closes the compact Click GUI.
- Five category columns: Combat, Movement, Player, Render, Misc.
- Render contains the Cape toggle and Black / White background selector.
- Custom avocado cape is rendered on the local player only.
- The cape uses Minecraft's `PlayerCapeModel` animation, so its motion follows the game's cape animation.
- Vanilla account cape rendering is suppressed for the local player while the Avocado cape is enabled.
- Other players are not given the Avocado cape by this mod.

## Build
- Java 21
- Gradle project using Fabric Loom
- Minecraft 1.21.11
- Fabric API 0.141.1+1.21.11

Open the project in IntelliJ IDEA and run Gradle `build`. The JAR will be in `build/libs/`.
The first Gradle sync requires an internet connection to download Minecraft and Fabric dependencies.

## Notes
This update adds the cape render layer. It has not been compiled or launched in a Minecraft client in this environment, so run a Gradle build and share any compiler output if an API or mapping mismatch appears.
