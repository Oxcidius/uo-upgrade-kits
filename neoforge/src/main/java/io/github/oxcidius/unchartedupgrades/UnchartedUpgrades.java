package io.github.oxcidius.unchartedupgrades;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.bus.api.IEventBus;

import java.util.Collection;

public final class UnchartedUpgrades {
    public static final String MOD_ID = "uncharted_upgrades";

    private UnchartedUpgrades() {
    }

    public static void init(IEventBus modEventBus) {
        UURegistries.register(modEventBus);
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


