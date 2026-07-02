package io.github.oxcidius.unchartedupgrades.datagen;

import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;

public final class UUDataGenerator implements DataGeneratorEntrypoint {
    @Override
    public void onInitializeDataGenerator(FabricDataGenerator generator) {
        FabricDataGenerator.Pack pack = generator.createPack();
        pack.addProvider(UURecipeProvider::new);
        pack.addProvider(UUTagProvider::new);
        pack.addProvider(UULootTableProvider::new);
        pack.addProvider(UUModelProvider::new);
        pack.addProvider(UUAdvancementProvider::new);
    }
}

