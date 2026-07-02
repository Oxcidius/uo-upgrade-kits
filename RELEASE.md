# Release Notes

## Project Links

- GitHub repository: `https://github.com/Oxcidius/Uncharted-Upgrades`
- Modrinth project: `F1pc3EK7`
- Modrinth slug: `uncharted-upgrades`

## Modrinth Dependencies

- Required: Fabric API, project ID `P7dR8mSH`
- Optional: Roughly Enough Items, project ID `nfn13YXA`
- Optional: Just Enough Items, project ID `u6dRKJwZ`
- Optional: Jade, project ID `nvQzSEkH`

## Secrets

- GitHub Actions expects a repository secret named `MODRINTH_TOKEN`.
- Do not commit the token value to this repository.

## Local Build

Use PrismLauncher's Java 25 runtime:

```powershell
$env:JAVA_HOME='C:\Users\KevinShaw\AppData\Roaming\PrismLauncher\java\java-runtime-epsilon'
$env:PATH="$env:JAVA_HOME\bin;$env:PATH"
.\gradlew.bat build
```

The build copies the jars to:

```text
C:\Users\KevinShaw\AppData\Roaming\PrismLauncher\instances\Uncharted Odyssey-26.2\minecraft\mods
C:\Users\KevinShaw\AppData\Roaming\PrismLauncher\instances\26.2-NeoForge\minecraft\mods
```

## Release Flow

1. Update `mod_version` in `gradle.properties`.
2. Run the local build and test the copied jar in PrismLauncher.
3. Commit and push the changes to GitHub.
4. Create a GitHub release named `v<mod_version>` and attach jars named:
   - `uncharted-upgrades-fabric-<mod_version>+26.2.jar`
   - `uncharted-upgrades-neoforge-<mod_version>+26.2.jar`
5. Run the `Publish to Modrinth` GitHub Actions workflow.
6. Use:
   - `release_tag`: `v<mod_version>`
   - `project_id`: `F1pc3EK7`
   - `version_number`: `<mod_version>`
   - `minecraft_version`: `26.2`
   - `requested_status`: `draft` until the Modrinth page has been checked.

## Preparing GitHub Release Assets

After all target Minecraft versions have been built into their Prism instances, run:

```powershell
.\scripts\prepare-modrinth-assets.ps1
```

The script reads `mod_version` from `gradle.properties` and writes release-ready files to:

```text
dist\modrinth
```

