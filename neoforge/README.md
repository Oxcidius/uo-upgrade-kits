# NeoForge Port Scaffold

This folder is the start of the NeoForge platform module for the Architectury-style conversion.

Current status: scaffold only. It is not wired into `settings.gradle` yet because common code still imports Fabric APIs directly for menu opening data, networking, loot events, creative tabs, block entity builders, tooltip callbacks, and upgrade-kit use events.

Confirmed target from official NeoForge Maven metadata: `net.neoforged:neoforge:26.2.0.7-beta`.

Next porting steps:
1. Move loader-neutral gameplay classes into a `common` source set/module.
2. Replace Fabric-only APIs with small platform services or Architectury API equivalents.
3. Add Fabric and NeoForge build modules that both consume common sources/resources.
4. Add NeoForge client setup and networking/menu equivalents.
5. Build and test Fabric first, then NeoForge.

