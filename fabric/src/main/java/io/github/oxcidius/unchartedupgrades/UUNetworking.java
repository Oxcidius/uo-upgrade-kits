package io.github.oxcidius.unchartedupgrades;

import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;

final class UUNetworking {
    private UUNetworking() {
    }

    static void register() {
        PayloadTypeRegistry.serverboundPlay().register(UUChestActionPayload.TYPE, UUChestActionPayload.CODEC);
        ServerPlayNetworking.registerGlobalReceiver(UUChestActionPayload.TYPE, (payload, context) ->
                context.server().execute(() -> {
                    if (context.player().containerMenu instanceof UUChestMenu menu) {
                        menu.handleButtonAction(context.player(), payload.action());
                    }
                })
        );
    }
}

