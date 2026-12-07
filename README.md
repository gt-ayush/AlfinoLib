# AlfinoLib

AlfinoLib is a Fabric library for datapack-backed data, custom payload networking,
commands, and shared GUI helpers.

## Development

- Minecraft: 26.3
- Fabric Loader: 0.20.1 or newer
- Fabric API: 0.169.0+26.3 or newer
- Fabric Loom: 1.19.7
- Java: 25

Minecraft 26.1 and later are unobfuscated, so this build uses Fabric Loom's
non-remapping plugin and does not require Yarn or Mojang mappings.

Build the mod with:

```shell
./gradlew build
```

The development client and server can be started with `./gradlew runClient` and
`./gradlew runServer`.
