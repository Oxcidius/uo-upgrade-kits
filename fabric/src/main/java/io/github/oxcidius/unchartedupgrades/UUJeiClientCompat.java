package io.github.oxcidius.unchartedupgrades;

import java.util.List;

import mezz.jei.api.IModPlugin;
import mezz.jei.api.JeiPlugin;
import mezz.jei.api.gui.handlers.IGuiContainerHandler;
import mezz.jei.api.registration.IGuiHandlerRegistration;
import net.minecraft.client.renderer.Rect2i;
import net.minecraft.resources.Identifier;

@JeiPlugin
public final class UUJeiClientCompat implements IModPlugin {
    private static final Identifier PLUGIN_ID = Identifier.fromNamespaceAndPath(UnchartedUpgrades.MOD_ID, "jei_plugin");

    @Override
    public Identifier getPluginUid() {
        return PLUGIN_ID;
    }

    @Override
    public void registerGuiHandlers(IGuiHandlerRegistration registration) {
        registration.addGuiContainerHandler(UUChestScreen.class, new UUChestGuiHandler());
    }

    private static final class UUChestGuiHandler implements IGuiContainerHandler<UUChestScreen> {
        @Override
        public List<Rect2i> getGuiExtraAreas(UUChestScreen screen) {
            return UnchartedUpgradesClientApi.getExtraAreas(screen);
        }
    }
}

