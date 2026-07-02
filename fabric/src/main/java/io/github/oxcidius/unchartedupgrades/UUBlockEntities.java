package io.github.oxcidius.unchartedupgrades;

import net.fabricmc.fabric.api.object.builder.v1.block.entity.FabricBlockEntityTypeBuilder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntityType;

import java.util.Collection;
import java.util.EnumMap;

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

    static void register() {
        for (UpgradeTier tier : UpgradeTier.values()) {
            registerCooking(tier);
            CHESTS.put(tier, Registry.register(
                    BuiltInRegistries.BLOCK_ENTITY_TYPE,
                    UURegistries.id(tier.id + "_chest"),
                    FabricBlockEntityTypeBuilder.create(
                            (pos, state) -> new UUChestBlockEntity(chest(tier), pos, state, tier),
                            UUBlocks.chest(tier)
                    ).build()
            ));
            BARRELS.put(tier, Registry.register(
                    BuiltInRegistries.BLOCK_ENTITY_TYPE,
                    UURegistries.id(tier.id + "_barrel"),
                    FabricBlockEntityTypeBuilder.create(
                            (pos, state) -> new UUBarrelBlockEntity(barrel(tier), pos, state, tier),
                            UUBlocks.barrel(tier)
                    ).build()
            ));
            HOPPERS.put(tier, Registry.register(
                    BuiltInRegistries.BLOCK_ENTITY_TYPE,
                    UURegistries.id(tier.id + "_hopper"),
                    FabricBlockEntityTypeBuilder.create(
                            (pos, state) -> new UUHopperBlockEntity(hopper(tier), pos, state, tier),
                            UUBlocks.hopper(tier)
                    ).build()
            ));

            Block[] shulkerBlocks = UUBlocks.shulkers(tier).values().toArray(Block[]::new);
            SHULKERS.put(tier, Registry.register(
                    BuiltInRegistries.BLOCK_ENTITY_TYPE,
                    UURegistries.id(tier.id + "_shulker_box"),
                    FabricBlockEntityTypeBuilder.create(
                            (pos, state) -> new UUShulkerBlockEntity(
                                    shulker(tier),
                                    pos,
                                    state,
                                    tier,
                                    ((UUShulkerBlock) state.getBlock()).getVariant()
                            ),
                            shulkerBlocks
                    ).build()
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

    private static void registerCooking(UpgradeTier tier) {
        EnumMap<CookingType, BlockEntityType<TieredCookingBlockEntity>> tierTypes =
                new EnumMap<>(CookingType.class);
        COOKING.put(tier, tierTypes);
        for (CookingType type : CookingType.values()) {
            tierTypes.put(type, Registry.register(
                    BuiltInRegistries.BLOCK_ENTITY_TYPE,
                    UURegistries.id(tier.id + "_" + type.id),
                    FabricBlockEntityTypeBuilder.create(
                            (pos, state) -> new TieredCookingBlockEntity(
                                    cooking(tier, type),
                                    pos,
                                    state,
                                    tier,
                                    type
                            ),
                            UUBlocks.cooking(tier, type)
                    ).build()
            ));
        }
    }
}

