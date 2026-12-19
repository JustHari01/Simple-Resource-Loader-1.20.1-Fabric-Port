# Simple Resource Loader (UNOFFICIAL)

An unofficial Fabric 1.20.1 backport of [Simple Resource Loader](https://github.com/Patbox/simple-resource-loader) by Patbox.

Load global or modpack resource packs and datapacks from folders or ZIP files. Put packs in `resources/resourcepack`, `resources/datapack` or `resources/common`, under either `required` or `optional`. Common packs are considered for both resource types.

## Requirements

- Minecraft Java 1.20.1
- Fabric Loader 0.16.14 or newer
- Fabric API and Java 17 or newer

## Validation

The build passed. An isolated Fabric server prelaunch probe verified the resource pack manager mixin, discovery of required and optional packs for both resource types, and required flags. Full world reload and client rendering remain unverified.

## License

The upstream project is distributed under LGPLv3. The original license and copyright notices are included. This backport is independent of the original author.

Port adaptation and validation used AI assistance.
