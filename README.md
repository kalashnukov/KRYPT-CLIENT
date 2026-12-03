# KRYPT CLIENT 0.1.0 (stage 1)

Client-side Fabric mod for Minecraft Java 1.21.11. Open the menu with **Right Shift**
(rebindable in Options > Controls > KRYPT CLIENT).

## Toolchain (from the official fabric-example-mod, branch 1.21.11)
- Minecraft 1.21.11, Java 21 (JDK 21 required)
- Fabric Loom 1.19-SNAPSHOT (plugin id `net.fabricmc.fabric-loom-remap`), Mojang mappings
- Fabric Loader 0.20.1, Fabric API 0.141.6+1.21.11
- Gradle 9.8.2 (downloaded automatically by the wrapper)

## Build
    ./gradlew build          (Windows: gradlew.bat build)

The mod JAR appears in `build/libs/krypt-client-0.1.0.jar`
(do NOT use the `-sources` jar). Put it into `.minecraft/mods` together with Fabric API 0.141.6+1.21.11.

Run in a dev environment: `./gradlew runClient`.

## Layout
- `src/main/resources/fabric.mod.json` - mod metadata (environment: client)
- `src/client/java` - all code (client-only mod, `splitEnvironmentSourceSets`)
- `src/client/resources/assets/krypt/lang` - key binding names

## Settings file
`.minecraft/config/krypt/settings.json`

## Build with GitHub Actions
1. Create a repository on GitHub and upload ALL files of this project (including the hidden `.github` folder
   and `gradle/wrapper/gradle-wrapper.jar`).
2. Open the **Actions** tab. The workflow "Build KRYPT CLIENT" starts on every push,
   or press **Run workflow** to start it manually.
3. When the run finishes, open it and download the artifact **krypt-client-jar** (contains `krypt-client-0.1.0.jar`).
   The artifact **build-log** always contains the full log, also when the build failed.
