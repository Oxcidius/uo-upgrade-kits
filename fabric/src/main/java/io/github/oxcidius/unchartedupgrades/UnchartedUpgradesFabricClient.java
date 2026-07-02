package io.github.oxcidius.unchartedupgrades;

import net.fabricmc.api.ClientModInitializer;

public final class UnchartedUpgradesFabricClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        UnchartedUpgradesClient.initClient();
    }
}

