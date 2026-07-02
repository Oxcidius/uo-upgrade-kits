package io.github.oxcidius.unchartedupgrades;

import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.component.BundleContents;
import net.neoforged.neoforge.registries.RegisterEvent;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;

final class UUItems {
    private static final EnumMap<UpgradeTier, Item> UPGRADE_KITS = new EnumMap<>(UpgradeTier.class);
    private static final EnumMap<UpgradeTier, Item> CONVERSION_KITS = new EnumMap<>(UpgradeTier.class);
    private static final EnumMap<UpgradeTier, List<Item>> BUNDLES = new EnumMap<>(UpgradeTier.class);
    private static Item kitTemplate;

    private UUItems() {
    }

    static void register(RegisterEvent event) {
        if (event.getRegistryKey() != BuiltInRegistries.ITEM.key()) {
            return;
        }

        kitTemplate = registerItem(event, "kit_template");
        for (UpgradeTier tier : UpgradeTier.values()) {
            UPGRADE_KITS.put(tier, registerItem(event, tier.id + "_upgrade_kit"));
            CONVERSION_KITS.put(tier, registerItem(event, tier.id + "_conversion_kit"));

            List<Item> tierBundles = new ArrayList<>();
            tierBundles.add(registerBundleItem(event, tier, null));
            for (UUShulkerVariant variant : UUShulkerVariant.values()) {
                if (variant != UUShulkerVariant.UNDYED) {
                    tierBundles.add(registerBundleItem(event, tier, variant));
                }
            }
            BUNDLES.put(tier, List.copyOf(tierBundles));
        }
    }

    static Item kitTemplate() {
        return kitTemplate;
    }

    static Item upgradeKit(UpgradeTier tier) {
        return UPGRADE_KITS.get(tier);
    }

    static Item conversionKit(UpgradeTier tier) {
        return CONVERSION_KITS.get(tier);
    }

    static boolean isConversionKit(Item item) {
        return CONVERSION_KITS.containsValue(item);
    }

    static List<Item> bundles(UpgradeTier tier) {
        return BUNDLES.get(tier);
    }

    private static Item registerItem(RegisterEvent event, String path) {
        Identifier id = UURegistries.id(path);
        ResourceKey<Item> key = ResourceKey.create(BuiltInRegistries.ITEM.key(), id);
        Item item = new Item(new Item.Properties().setId(key).stacksTo(64));
        event.register(BuiltInRegistries.ITEM.key(), id, () -> item);
        return item;
    }

    private static Item registerBundleItem(RegisterEvent event, UpgradeTier tier, UUShulkerVariant variant) {
        String path = variant == null
                ? tier.id + "_bundle"
                : tier.id + "_" + variant.id + "_bundle";
        Identifier id = UURegistries.id(path);
        ResourceKey<Item> key = ResourceKey.create(BuiltInRegistries.ITEM.key(), id);
        Item.Properties properties = new Item.Properties()
                .setId(key)
                .stacksTo(1)
                .component(DataComponents.BUNDLE_CONTENTS, BundleContents.EMPTY);
        Item item = new TieredBundleItem(tier, properties);
        event.register(BuiltInRegistries.ITEM.key(), id, () -> item);
        return item;
    }
}

