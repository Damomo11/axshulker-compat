# AxShulker Compat

A client-side Fabric mod for shulker box comparisons on servers using AxShulkers.
Use the same `axshulker-compat-0.3.0.jar` on Minecraft 1.21.11, 26.1.x, 26.2 and 26.3.

## Installation

1. Use Fabric Loader 0.19.5 or newer. Use Java 21 for Minecraft 1.21.11 and Java 25 for 26.x.
2. Install the inventory mods you use and their dependencies for your Minecraft version.
3. Remove older AxShulker Compat jars and put the [universal jar](https://github.com/Damomo11/axshulker-compat/releases/latest) in the client `mods` folder.

The bridge detects these optional integrations independently.

| Integration | Behaviour |
| --- | --- |
| Item Scroller | Compares stacks when moving items |
| Inventory Profiles Next | Keeps shulker box equality and hash codes consistent |
| Tweakeroo | Checks shulker boxes during hand restocking and slot lookup |

## Configuration

The first launch creates `config/axshulker-compat/ignored-components.txt`.
By default, only `minecraft:custom_data` is ignored for shulker boxes.
Boxes with different contents or colours remain distinct. Other items keep their custom data in comparisons.

Add one component ID per line to ignore additional components. Keep `minecraft:container` out of the file to preserve content checks.
Set `enabled=false` to stop ignoring components. Restart the client after editing.

## Building

Run `./gradlew clean build` (Windows `gradlew.bat clean build`) with JDK 25.
The installable file is `build/libs/axshulker-compat-0.3.0.jar`.

The root project compiles the 26.x hooks against Minecraft 26.2.
The legacy subproject uses the same Java sources with Mojang mappings for 1.21.11.
Loom remaps the legacy classes to Fabric intermediary names. The root jar includes both sets
of hooks and a single configuration and entrypoint pair. The mixin plugin only selects hooks for the running game and installed mods.
`check` runs `verifyUniversalJar` to check class versions, packaged hooks and stack descriptors.
