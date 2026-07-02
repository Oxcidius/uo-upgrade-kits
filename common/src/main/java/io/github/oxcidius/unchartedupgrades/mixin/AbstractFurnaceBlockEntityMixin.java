package io.github.oxcidius.unchartedupgrades.mixin;

import io.github.oxcidius.unchartedupgrades.CookingSpeedProvider;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.AbstractCookingRecipe;
import net.minecraft.world.level.block.entity.AbstractFurnaceBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(AbstractFurnaceBlockEntity.class)
public abstract class AbstractFurnaceBlockEntityMixin {
    @Shadow
    private int cookingTotalTime;

    @Shadow
    private static int getTotalCookTime(ServerLevel level, AbstractFurnaceBlockEntity furnace) {
        throw new AssertionError();
    }

    @Inject(method = "setItem", at = @At("TAIL"))
    private void uncharted_upgrades$scaleInsertedCookTime(int slot, ItemStack stack, CallbackInfo ci) {
        AbstractFurnaceBlockEntity furnace = (AbstractFurnaceBlockEntity) (Object) this;
        if (slot == 0
                && !stack.isEmpty()
                && furnace.getLevel() instanceof ServerLevel serverLevel
                && furnace instanceof CookingSpeedProvider cookingSpeedProvider) {
            int totalCookTime = getTotalCookTime(serverLevel, furnace);
            this.cookingTotalTime = uncharted_upgrades$scaleDuration(
                    totalCookTime,
                    cookingSpeedProvider.uu$getCookSpeedMultiplier()
            );
        }
    }

    @Redirect(
            method = "serverTick",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/world/item/crafting/AbstractCookingRecipe;cookingTime()I")
    )
    private static int uncharted_upgrades$scaleNextRecipeCookTime(
            AbstractCookingRecipe recipe,
            ServerLevel level,
            BlockPos pos,
            BlockState state,
            AbstractFurnaceBlockEntity furnace
    ) {
        int totalCookTime = recipe.cookingTime();
        if (furnace instanceof CookingSpeedProvider cookingSpeedProvider) {
            return uncharted_upgrades$scaleDuration(
                    totalCookTime,
                    cookingSpeedProvider.uu$getCookSpeedMultiplier()
            );
        }
        return totalCookTime;
    }

    private static int uncharted_upgrades$scaleDuration(int duration, double multiplier) {
        if (multiplier > 0.0D && multiplier != 1.0D) {
            return Math.max(1, (int) Math.ceil(duration / multiplier));
        }
        return duration;
    }

}


