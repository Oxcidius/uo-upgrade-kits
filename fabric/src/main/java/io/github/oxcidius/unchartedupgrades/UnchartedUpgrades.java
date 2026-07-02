package io.github.oxcidius.unchartedupgrades;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntityType;

import java.util.Collection;

public final class UnchartedUpgrades {
    public static final String MOD_ID = "uncharted_upgrades";

    private UnchartedUpgrades() {
    }

    public static void init() {
        UURegistries.register();
        UUNetworking.register();
        UUUpgradeService.register();
        UULootIntegration.register();
    }

    public static boolean isSuppressingContainerDrops(BlockPos pos) {
        return UUUpgradeService.isSuppressingContainerDrops(pos);
    }

    public static Collection<BlockEntityType<UUShulkerBlockEntity>> shulkerBlockEntityTypes() {
        return UURegistries.shulkerBlockEntityTypes();
    }
}

