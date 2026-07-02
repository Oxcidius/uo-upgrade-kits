package io.github.oxcidius.unchartedupgrades;

import net.minecraft.ChatFormatting;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.Block;
import snownee.jade.api.BlockAccessor;
import snownee.jade.api.IBlockComponentProvider;
import snownee.jade.api.ITooltip;
import snownee.jade.api.IWailaClientRegistration;
import snownee.jade.api.IWailaPlugin;
import snownee.jade.api.WailaPlugin;
import snownee.jade.api.config.IPluginConfig;

@WailaPlugin(UnchartedUpgradesConstants.MOD_ID)
public final class UUJadePlugin implements IWailaPlugin {
    private static final Identifier PROVIDER_ID = Identifier.fromNamespaceAndPath(
            UnchartedUpgradesConstants.MOD_ID,
            "block_tooltip"
    );

    @Override
    public void registerClient(IWailaClientRegistration registration) {
        registration.addConfig(PROVIDER_ID, true);
        registration.registerBlockComponent(UUBlockComponentProvider.INSTANCE, Block.class);
    }

    private enum UUBlockComponentProvider implements IBlockComponentProvider {
        INSTANCE;

        @Override
        public Identifier getUid() {
            return PROVIDER_ID;
        }

        @Override
        public void appendTooltip(ITooltip tooltip, BlockAccessor accessor, IPluginConfig config) {
            Identifier id = BuiltInRegistries.BLOCK.getKey(accessor.getBlock());
            if (!UnchartedUpgradesConstants.MOD_ID.equals(id.getNamespace())) {
                return;
            }

            String path = id.getPath();
            UpgradeTier tier = UpgradeTier.fromPath(path);
            if (tier != null) {
                tooltip.add(Component.translatable(
                        "tooltip.uncharted_upgrades.tier",
                        Component.translatable("tooltip.uncharted_upgrades.tier." + tier.id)
                                .withStyle(tier.tooltipColor)
                ).withStyle(ChatFormatting.GRAY));
            }
            tooltip.add(Component.translatable(descriptionKey(path)).withStyle(ChatFormatting.DARK_GRAY));
        }

        private static String descriptionKey(String path) {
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
}
