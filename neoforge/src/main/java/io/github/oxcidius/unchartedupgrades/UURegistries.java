package io.github.oxcidius.unchartedupgrades;

import net.minecraft.resources.Identifier;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.RegisterEvent;

import java.util.Collection;

final class UURegistries {
    private UURegistries() {
    }

    static void register(IEventBus modEventBus) {
        modEventBus.addListener(UURegistries::registerEvent);
    }

    private static void registerEvent(RegisterEvent event) {
        UUBlocks.register(event);
        UUBlockEntities.register(event);
        UUMenus.register(event);
        UUItems.register(event);
        UUCreativeTab.register(event);
    }

    static MenuType<UUChestMenu> chestMenu() {
        return UUMenus.chest();
    }

    static Collection<BlockEntityType<UUChestBlockEntity>> chestBlockEntityTypes() {
        return UUBlockEntities.chestTypes();
    }

    static Collection<BlockEntityType<UUShulkerBlockEntity>> shulkerBlockEntityTypes() {
        return UUBlockEntities.shulkerTypes();
    }

    static Item upgradeKit(UpgradeTier tier) {
        return UUItems.upgradeKit(tier);
    }

    static Item conversionKit(UpgradeTier tier) {
        return UUItems.conversionKit(tier);
    }

    static boolean isConversionKit(Item item) {
        return UUItems.isConversionKit(item);
    }

    static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(UnchartedUpgrades.MOD_ID, path);
    }
}

