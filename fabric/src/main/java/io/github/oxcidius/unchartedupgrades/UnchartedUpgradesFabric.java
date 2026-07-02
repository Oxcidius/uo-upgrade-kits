package io.github.oxcidius.unchartedupgrades;

import net.fabricmc.api.ModInitializer;

public final class UnchartedUpgradesFabric implements ModInitializer {
    @Override
    public void onInitialize() {
        UnchartedUpgrades.init();
    }
}

