# Fabric Platform

The current root project is still the working Fabric build. Fabric entrypoints now call shared `UnchartedUpgrades.init()` and `UnchartedUpgradesClient.initClient()` methods through thin Fabric wrappers.

