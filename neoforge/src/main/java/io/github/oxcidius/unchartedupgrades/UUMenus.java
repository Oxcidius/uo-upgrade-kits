package io.github.oxcidius.unchartedupgrades;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.inventory.MenuType;
import net.neoforged.neoforge.common.extensions.IMenuTypeExtension;
import net.neoforged.neoforge.registries.RegisterEvent;

final class UUMenus {
    private static MenuType<UUChestMenu> chest;

    private UUMenus() {
    }

    static void register(RegisterEvent event) {
        if (event.getRegistryKey() != BuiltInRegistries.MENU.key()) {
            return;
        }

        chest = IMenuTypeExtension.create((containerId, inventory, buffer) ->
                new UUChestMenu(containerId, inventory, buffer.readVarInt())
        );
        event.register(BuiltInRegistries.MENU.key(), UURegistries.id("uu_chest"), () -> chest);
    }

    static MenuType<UUChestMenu> chest() {
        return chest;
    }
}
