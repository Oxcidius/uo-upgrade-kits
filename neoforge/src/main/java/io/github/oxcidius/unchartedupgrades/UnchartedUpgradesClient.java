package io.github.oxcidius.unchartedupgrades;

import net.minecraft.ChatFormatting;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderers;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Util;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModList;
import net.neoforged.fml.loading.FMLPaths;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;
import net.neoforged.neoforge.client.event.RegisterClientTooltipComponentFactoriesEvent;
import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.entity.player.ItemTooltipEvent;

import java.io.IOException;
import java.util.List;
import java.nio.file.Files;
import java.nio.file.Path;

public final class UnchartedUpgradesClient {
    private UnchartedUpgradesClient() {
    }

    public static void initClient(IEventBus modEventBus) {
        modEventBus.addListener(UnchartedUpgradesClient::registerMenuScreens);
        modEventBus.addListener(UnchartedUpgradesClient::registerBlockEntityRenderers);
        modEventBus.addListener(UnchartedUpgradesClient::registerClientTooltipComponents);
        NeoForge.EVENT_BUS.addListener(UnchartedUpgradesClient::addItemTooltip);
        registerJeiConfigFolderFallback();
    }

    private static void registerMenuScreens(RegisterMenuScreensEvent event) {
        event.register(UURegistries.chestMenu(), UUChestScreen::new);
        if (ModList.get().isLoaded("trashslot")) {
            UUTrashSlotCompat.register();
        }
    }

    private static void registerBlockEntityRenderers(EntityRenderersEvent.RegisterRenderers event) {
        UURegistries.chestBlockEntityTypes().forEach(type ->
                BlockEntityRenderers.register(type, UUChestBlockEntityRenderer::new)
        );
        UURegistries.shulkerBlockEntityTypes().forEach(type ->
                BlockEntityRenderers.register(type, UUShulkerBlockEntityRenderer::new)
        );
    }

    private static void registerClientTooltipComponents(RegisterClientTooltipComponentFactoriesEvent event) {
        event.register(TieredBundleTooltip.class, TieredBundleClientTooltip::new);
    }

    private static void registerJeiConfigFolderFallback() {
        ModList.get().getModContainerById("jei").ifPresent(container -> {
            if (container.getCustomExtension(IConfigScreenFactory.class).isPresent()) {
                return;
            }
            container.registerExtensionPoint(IConfigScreenFactory.class, (modContainer, parent) -> {
                openJeiConfigFolder();
                return parent;
            });
        });
    }

    private static void openJeiConfigFolder() {
        Path configDirectory = FMLPaths.CONFIGDIR.get().resolve("jei").toAbsolutePath().normalize();
        try {
            Files.createDirectories(configDirectory);
            Util.getPlatform().openPath(configDirectory);
        } catch (IOException exception) {
            Util.getPlatform().openPath(FMLPaths.CONFIGDIR.get());
        }
    }

    private static void addItemTooltip(ItemTooltipEvent event) {
        addUUTooltip(event.getItemStack(), event.getToolTip());
    }

    private static void addUUTooltip(net.minecraft.world.item.ItemStack stack, List<Component> lines) {
        Identifier id = BuiltInRegistries.ITEM.getKey(stack.getItem());
        if (!UnchartedUpgrades.MOD_ID.equals(id.getNamespace())) {
            return;
        }

        String path = id.getPath();
        UpgradeTier tier = UpgradeTier.fromPath(path);
        int insertAt = Math.min(1, lines.size());
        if (tier != null) {
            lines.add(insertAt++, Component.translatable(
                    "tooltip.uncharted_upgrades.tier",
                    Component.translatable("tooltip.uncharted_upgrades.tier." + tier.id)
                            .withStyle(tier.tooltipColor)
            ).withStyle(ChatFormatting.GRAY));
        }
        lines.add(insertAt, Component.translatable(descriptionKey(path)).withStyle(ChatFormatting.DARK_GRAY));
    }

    private static String descriptionKey(String path) {
        if (path.contains("bundle")) {
            return "tooltip.uncharted_upgrades.description.bundle";
        }
        if (path.contains("chest") || path.contains("barrel") || path.contains("shulker")) {
            return "tooltip.uncharted_upgrades.description.storage";
        }
        if (path.contains("hopper")) {
            return "tooltip.uncharted_upgrades.description.hopper";
        }
        if (path.contains("furnace") || path.contains("smoker")) {
            return "tooltip.uncharted_upgrades.description.cooking";
        }
        return "tooltip.uncharted_upgrades.description.kit";
    }
}
