package io.github.oxcidius.unchartedupgrades;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.Sheets;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.blockentity.ShulkerBoxRenderer;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.resources.model.sprite.SpriteId;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.ShulkerBoxBlock;
import net.minecraft.world.phys.Vec3;

import java.util.EnumMap;

public final class UUShulkerBlockEntityRenderer implements BlockEntityRenderer<UUShulkerBlockEntity, UUShulkerRenderState> {
    private static final EnumMap<UpgradeTier, EnumMap<UUShulkerVariant, SpriteId>> SPRITES =
            createSprites();
    private final ShulkerBoxRenderer renderer;

    public UUShulkerBlockEntityRenderer(BlockEntityRendererProvider.Context context) {
        renderer = new ShulkerBoxRenderer(context);
    }

    @Override
    public UUShulkerRenderState createRenderState() {
        return new UUShulkerRenderState();
    }

    @Override
    public void extractRenderState(
            UUShulkerBlockEntity blockEntity,
            UUShulkerRenderState state,
            float partialTick,
            Vec3 cameraPos,
            ModelFeatureRenderer.CrumblingOverlay crumblingOverlay
    ) {
        BlockEntityRenderer.super.extractRenderState(blockEntity, state, partialTick, cameraPos, crumblingOverlay);
        state.direction = blockEntity.getBlockState().getValue(ShulkerBoxBlock.FACING);
        state.progress = blockEntity.getProgress(partialTick);
        state.sprite = SPRITES.get(blockEntity.getTier()).get(blockEntity.getVariant());
    }

    @Override
    public void submit(UUShulkerRenderState state, PoseStack poseStack, SubmitNodeCollector collector, CameraRenderState cameraState) {
        poseStack.pushPose();
        poseStack.mulPose(ShulkerBoxRenderer.modelTransform(state.direction));
        renderer.submit(
                poseStack,
                collector,
                state.lightCoords,
                OverlayTexture.NO_OVERLAY,
                state.progress,
                state.breakProgress,
                state.sprite,
                0
        );
        poseStack.popPose();
    }

    private static EnumMap<UpgradeTier, EnumMap<UUShulkerVariant, SpriteId>> createSprites() {
        EnumMap<UpgradeTier, EnumMap<UUShulkerVariant, SpriteId>> sprites =
                new EnumMap<>(UpgradeTier.class);
        for (UpgradeTier tier : UpgradeTier.values()) {
            EnumMap<UUShulkerVariant, SpriteId> tierSprites =
                    new EnumMap<>(UUShulkerVariant.class);
            for (UUShulkerVariant variant : UUShulkerVariant.values()) {
                tierSprites.put(variant, new SpriteId(
                        Sheets.SHULKER_SHEET,
                        Identifier.fromNamespaceAndPath(
                                UnchartedUpgrades.MOD_ID,
                                "entity/shulker/" + variant.textureId(tier)
                        )
                ));
            }
            sprites.put(tier, tierSprites);
        }
        return sprites;
    }
}

