package io.github.oxcidius.unchartedupgrades.neoforge;

import io.github.oxcidius.unchartedupgrades.UnchartedUpgrades;
import io.github.oxcidius.unchartedupgrades.UnchartedUpgradesClient;
import io.github.oxcidius.unchartedupgrades.UUNetworking;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.loading.FMLEnvironment;
import net.neoforged.api.distmarker.Dist;

@Mod(UnchartedUpgrades.MOD_ID)
public final class UnchartedUpgradesNeoForge {
    public UnchartedUpgradesNeoForge(IEventBus modEventBus) {
        UnchartedUpgrades.init(modEventBus);
        modEventBus.addListener(UUNetworking::register);
        if (FMLEnvironment.getDist() == Dist.CLIENT) {
            UnchartedUpgradesClient.initClient(modEventBus);
        }
    }
}


