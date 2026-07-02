package io.github.oxcidius.unchartedupgrades;

import net.fabricmc.fabric.api.menu.v1.ExtendedMenuType;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.world.inventory.MenuType;

final class UUMenus {
    private static MenuType<UUChestMenu> chest;

    private UUMenus() {
    }

    static void register() {
        chest = Registry.register(
                BuiltInRegistries.MENU,
                UURegistries.id("uu_chest"),
                new ExtendedMenuType<>(UUChestMenu::new, ByteBufCodecs.VAR_INT)
        );
    }

    static MenuType<UUChestMenu> chest() {
        return chest;
    }
}

