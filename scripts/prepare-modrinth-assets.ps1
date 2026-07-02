param(
    [string] $Version,
    [string] $MinecraftVersion,
    [string] $OutputDirectory = "dist\modrinth"
)

$ErrorActionPreference = "Stop"

$repoRoot = Resolve-Path (Join-Path $PSScriptRoot "..")
$roamingRoot = Resolve-Path (Join-Path $repoRoot "..\..")
$instancesRoot = Resolve-Path (Join-Path $roamingRoot "PrismLauncher\instances")
$outputPath = Join-Path $repoRoot $OutputDirectory

if ([string]::IsNullOrWhiteSpace($Version)) {
    $propertiesPath = Join-Path $repoRoot "gradle.properties"
    $versionLine = Get-Content -LiteralPath $propertiesPath |
        Where-Object { $_ -match '^mod_version=' } |
        Select-Object -First 1

    if ($versionLine -notmatch '^mod_version=(?<Version>.+)$') {
        throw "Could not read mod_version from $propertiesPath"
    }

    $Version = $Matches.Version.Trim()
}

if ([string]::IsNullOrWhiteSpace($MinecraftVersion)) {
    $propertiesPath = Join-Path $repoRoot "gradle.properties"
    $minecraftLine = Get-Content -LiteralPath $propertiesPath |
        Where-Object { $_ -match '^minecraft_version=' } |
        Select-Object -First 1

    if ($minecraftLine -notmatch '^minecraft_version=(?<MinecraftVersion>.+)$') {
        throw "Could not read minecraft_version from $propertiesPath"
    }

    $MinecraftVersion = $Matches.MinecraftVersion.Trim()
}

New-Item -ItemType Directory -Path $outputPath -Force | Out-Null
Get-ChildItem -LiteralPath $outputPath -Filter "uncharted-upgrades-*.jar" -File |
    Remove-Item -Force

$sources = @(
    @{
        Loader = "fabric"
        Minecraft = $MinecraftVersion
        Path = Join-Path $instancesRoot "Uncharted Odyssey-$MinecraftVersion\minecraft\mods\uncharted-upgrades-$Version.jar"
    },
    @{
        Loader = "neoforge"
        Minecraft = $MinecraftVersion
        Path = Join-Path $instancesRoot "$MinecraftVersion-NeoForge\minecraft\mods\uncharted-upgrades-neoforge-$Version.jar"
    }
)

foreach ($source in $sources) {
    if (!(Test-Path -LiteralPath $source.Path)) {
        throw "Missing $($source.Loader) jar for Minecraft $($source.Minecraft): $($source.Path)"
    }

    $target = Join-Path $outputPath "uncharted-upgrades-$($source.Loader)-$Version+$($source.Minecraft).jar"
    Copy-Item -LiteralPath $source.Path -Destination $target -Force
    Write-Host "Prepared $target"
}
