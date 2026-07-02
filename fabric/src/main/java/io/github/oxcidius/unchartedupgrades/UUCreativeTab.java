package io.github.oxcidius.unchartedupgrades;

import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;

final class UUCreativeTab {
    private UUCreativeTab() {
    }

    static void register() {
        CreativeModeTab tab = FabricCreativeModeTab.builder()
                .title(Component.translatable("itemGroup.uncharted_upgrades.main"))
                .icon(() -> new ItemStack(UUItems.kitTemplate()))
                .displayItems((parameters, output) -> {
                    output.accept(UUItems.kitTemplate());
                    for (UpgradeTier tier : UpgradeTier.values()) {
                        output.accept(UUItems.upgradeKit(tier));
                        output.accept(UUItems.conversionKit(tier));
                    }
                    for (UpgradeTier tier : UpgradeTier.values()) {
                        for (CookingType type : CookingType.values()) {
                            output.accept(UUBlocks.cooking(tier, type));
                        }
                    }
                    for (UpgradeTier tier : UpgradeTier.values()) {
                        output.accept(UUBlocks.chest(tier));
                    }
                    for (UpgradeTier tier : UpgradeTier.values()) {
                        output.accept(UUBlocks.barrel(tier));
                    }
                    for (UpgradeTier tier : UpgradeTier.values()) {
                        UUBlocks.shulkers(tier).values().forEach(output::accept);
                    }
                    for (UpgradeTier tier : UpgradeTier.values()) {
                        output.accept(UUBlocks.hopper(tier));
                    }
                    for (UpgradeTier tier : UpgradeTier.values()) {
                        UUItems.bundles(tier).forEach(output::accept);
                    }
                })
                .build();
        Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, UURegistries.id("main"), tab);
    }
}

