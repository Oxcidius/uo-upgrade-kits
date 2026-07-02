package io.github.oxcidius.unchartedupgrades;

import java.util.List;

import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.renderer.Rect2i;

public final class UnchartedUpgradesClientApi {
    private UnchartedUpgradesClientApi() {
    }

    public static boolean isStorageScreen(Screen screen) {
        return screen instanceof UUChestScreen;
    }

    public static List<Rect2i> getExtraAreas(Screen screen) {
        if (screen instanceof UUChestScreen uuScreen && uuScreen.hasScrollbar()) {
            return List.of(new Rect2i(
                    uuScreen.getScrollbarX(),
                    uuScreen.getScrollbarY(),
                    uuScreen.getScrollbarWidth(),
                    uuScreen.getScrollbarHeight()
            ));
        }
        return List.of();
    }
}

