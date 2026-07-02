package io.github.oxcidius.unchartedupgrades;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.registries.RegisterEvent;

final class UUCreativeTab {
    static final ResourceKey<CreativeModeTab> MAIN = ResourceKey.create(BuiltInRegistries.CREATIVE_MODE_TAB.key(), UURegistries.id("main"));

    private UUCreativeTab() {
    }

    static void register(RegisterEvent event) {
        if (event.getRegistryKey() != BuiltInRegistries.CREATIVE_MODE_TAB.key()) {
            return;
        }

        CreativeModeTab tab = CreativeModeTab.builder()
                .title(Component.translatable("itemGroup.uncharted_upgrades.main"))
                .icon(() -> new ItemStack(UUItems.kitTemplate()))
                .displayItems((parameters, output) -> addDisplayItems(output))
                .build();
        event.register(BuiltInRegistries.CREATIVE_MODE_TAB.key(), UURegistries.id("main"), () -> tab);
    }

    private static void addDisplayItems(CreativeModeTab.Output output) {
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
    }
}
