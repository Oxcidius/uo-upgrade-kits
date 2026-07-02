package io.github.oxcidius.unchartedupgrades;

import net.minecraft.core.BlockPos;

import java.util.HashSet;
import java.util.Set;

public final class UUDropSuppression {
    private static final ThreadLocal<Set<BlockPos>> SUPPRESSED_DROP_POSITIONS = new ThreadLocal<>();

    private UUDropSuppression() {
    }

    public static void suppress(BlockPos pos) {
        Set<BlockPos> positions = SUPPRESSED_DROP_POSITIONS.get();
        if (positions == null) {
            positions = new HashSet<>();
            SUPPRESSED_DROP_POSITIONS.set(positions);
        }
        positions.add(pos.immutable());
    }

    public static void unsuppress(BlockPos pos) {
        Set<BlockPos> positions = SUPPRESSED_DROP_POSITIONS.get();
        if (positions == null) {
            return;
        }
        positions.remove(pos);
        if (positions.isEmpty()) {
            SUPPRESSED_DROP_POSITIONS.remove();
        }
    }

    public static boolean isSuppressing(BlockPos pos) {
        Set<BlockPos> positions = SUPPRESSED_DROP_POSITIONS.get();
        return positions != null && positions.contains(pos);
    }
}
