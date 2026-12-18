# Book Save Confirmation

[![CurseForge](https://img.shields.io/badge/CurseForge-f16436?style=for-the-badge&logo=curseforge&logoColor=white)](https://www.curseforge.com/minecraft/mc-mods/book-save-confirmation)
[![Modrinth](https://img.shields.io/badge/Modrinth-1bd96a?style=for-the-badge&logo=modrinth&logoColor=white)](https://modrinth.com/mod/book-save-confirmation)

Book Save Confirmation asks before you discard changes to a writable book. Press Esc after editing to open the confirmation screen. Choose Yes to discard your edits or No to return to the book. Use Done to save as usual. If you undo your edits or only add empty pages at the end, the book closes without a prompt.

## Installation

Install the JAR for your Minecraft version and loader on the client. Fabric also requires [Fabric API](https://modrinth.com/mod/fabric-api). Servers need no changes.

## Supported versions

| Minecraft | Branch | Java | Gradle | Loaders |
| --- | --- | --- | --- | --- |
| 26.4, 26.4.1 | master | 25 | 9.9.3 | Fabric, NeoForge |
| 26.1.2 | mc-26.1.2 | 25 | 9.9.3 | Fabric, NeoForge |
| 1.21.1 | mc-1.21.1 | 21 | 8.14.8 | Fabric, NeoForge |

## Development

Check out the branch for your Minecraft version and set `JAVA_HOME` to the matching JDK. The Architectury build combines the shared code in `common` with each loader's entry point and resources.

    ./gradlew :common:test :fabric:build :neoforge:build

Find the production JARs in `fabric/build/libs` and `neoforge/build/libs`. Release tooling uses `bun install --frozen-lockfile` and semantic-release.

## License

[GNU Affero General Public License v3.0](LICENSE)
