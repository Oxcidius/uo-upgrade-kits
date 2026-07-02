package io.github.oxcidius.unchartedupgrades;

import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;

public final class UUNetworking {
    private UUNetworking() {
    }

    public static void register(RegisterPayloadHandlersEvent event) {
        event.registrar("1")
                .playToServer(UUChestActionPayload.TYPE, UUChestActionPayload.CODEC, (payload, context) -> {
                    if (context.player().containerMenu instanceof UUChestMenu menu) {
                        menu.handleButtonAction(context.player(), payload.action());
                    }
                });
    }
}

