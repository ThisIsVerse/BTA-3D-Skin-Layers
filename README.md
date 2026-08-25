# BTA 3D Skin Layers

BTA 3D Skin Layers brings voxel skin overlays to Better than Adventure 8.0.1. The second layer of a player skin is split into individual cubes instead of being rendered as a flat box around the player model.

## Features

- Voxel hat, jacket, sleeve, and pants layers.
- Support for both Steve and Alex player models.
- Respects each skin layer toggle in the player settings.
- Client side only, it does not need to be installed on a server.
- Optional integration with BTA Skulls for voxel player heads.

## Install

1. Install Better than Adventure 8.0.1 with Babric Loader.
2. Put the BTA 3D Skin Layers JAR in the instance's `mods` folder.

## Build

The project targets Java 17. On Windows, run:

```powershell
.\gradlew.bat build
```

The finished JAR is written to `build/libs/`.

## License

Original 3D Skin Layers by tr7zw. BTA port by Verse.

This port is distributed under the included tr7zw Protective License. Commercial use and monetary compensation are not permitted. See [LICENSE](LICENSE) and [NOTICE](NOTICE).
