package io.github.oxcidius.unchartedupgrades;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.neoforge.registries.RegisterEvent;

import java.util.Collection;
import java.util.EnumMap;
import java.util.Set;

final class UUBlockEntities {
    private static final EnumMap<UpgradeTier, BlockEntityType<UUChestBlockEntity>> CHESTS =
            new EnumMap<>(UpgradeTier.class);
    private static final EnumMap<UpgradeTier, BlockEntityType<UUBarrelBlockEntity>> BARRELS =
            new EnumMap<>(UpgradeTier.class);
    private static final EnumMap<UpgradeTier, BlockEntityType<UUHopperBlockEntity>> HOPPERS =
            new EnumMap<>(UpgradeTier.class);
    private static final EnumMap<UpgradeTier, BlockEntityType<UUShulkerBlockEntity>> SHULKERS =
            new EnumMap<>(UpgradeTier.class);
    private static final EnumMap<UpgradeTier, EnumMap<CookingType, BlockEntityType<TieredCookingBlockEntity>>> COOKING =
            new EnumMap<>(UpgradeTier.class);

    private UUBlockEntities() {
    }

    static void register(RegisterEvent event) {
        if (event.getRegistryKey() != BuiltInRegistries.BLOCK_ENTITY_TYPE.key()) {
            return;
        }

        for (UpgradeTier tier : UpgradeTier.values()) {
            registerCooking(event, tier);
            CHESTS.put(tier, registerBlockEntity(
                    event,
                    tier.id + "_chest",
                    new BlockEntityType<UUChestBlockEntity>(
                            (pos, state) -> new UUChestBlockEntity(chest(tier), pos, state, tier),
                            Set.of(UUBlocks.chest(tier))
                    )
            ));
            BARRELS.put(tier, registerBlockEntity(
                    event,
                    tier.id + "_barrel",
                    new BlockEntityType<UUBarrelBlockEntity>(
                            (pos, state) -> new UUBarrelBlockEntity(barrel(tier), pos, state, tier),
                            Set.of(UUBlocks.barrel(tier))
                    )
            ));
            HOPPERS.put(tier, registerBlockEntity(
                    event,
                    tier.id + "_hopper",
                    new BlockEntityType<UUHopperBlockEntity>(
                            (pos, state) -> new UUHopperBlockEntity(hopper(tier), pos, state, tier),
                            Set.of(UUBlocks.hopper(tier))
                    )
            ));

            Block[] shulkerBlocks = UUBlocks.shulkers(tier).values().toArray(Block[]::new);
            SHULKERS.put(tier, registerBlockEntity(
                    event,
                    tier.id + "_shulker_box",
                    new BlockEntityType<UUShulkerBlockEntity>(
                            (pos, state) -> new UUShulkerBlockEntity(
                                    shulker(tier),
                                    pos,
                                    state,
                                    tier,
                                    ((UUShulkerBlock) state.getBlock()).getVariant()
                            ),
                            Set.of(shulkerBlocks)
                    )
            ));
        }
    }

    static BlockEntityType<UUChestBlockEntity> chest(UpgradeTier tier) {
        return CHESTS.get(tier);
    }

    static BlockEntityType<UUBarrelBlockEntity> barrel(UpgradeTier tier) {
        return BARRELS.get(tier);
    }

    static BlockEntityType<UUHopperBlockEntity> hopper(UpgradeTier tier) {
        return HOPPERS.get(tier);
    }

    static BlockEntityType<UUShulkerBlockEntity> shulker(UpgradeTier tier) {
        return SHULKERS.get(tier);
    }

    static BlockEntityType<TieredCookingBlockEntity> cooking(UpgradeTier tier, CookingType type) {
        return COOKING.get(tier).get(type);
    }

    static Collection<BlockEntityType<UUChestBlockEntity>> chestTypes() {
        return CHESTS.values();
    }

    static Collection<BlockEntityType<UUShulkerBlockEntity>> shulkerTypes() {
        return SHULKERS.values();
    }

    private static void registerCooking(RegisterEvent event, UpgradeTier tier) {
        EnumMap<CookingType, BlockEntityType<TieredCookingBlockEntity>> tierTypes =
                new EnumMap<>(CookingType.class);
        COOKING.put(tier, tierTypes);
        for (CookingType type : CookingType.values()) {
            tierTypes.put(type, registerBlockEntity(
                    event,
                    tier.id + "_" + type.id,
                    new BlockEntityType<TieredCookingBlockEntity>(
                            (pos, state) -> new TieredCookingBlockEntity(
                                    cooking(tier, type),
                                    pos,
                                    state,
                                    tier,
                                    type
                            ),
                            Set.of(UUBlocks.cooking(tier, type))
                    )
            ));
        }
    }

    private static <T extends net.minecraft.world.level.block.entity.BlockEntity> BlockEntityType<T> registerBlockEntity(
            RegisterEvent event,
            String path,
            BlockEntityType<T> type
    ) {
        event.register(BuiltInRegistries.BLOCK_ENTITY_TYPE.key(), UURegistries.id(path), () -> type);
        return type;
    }
}
