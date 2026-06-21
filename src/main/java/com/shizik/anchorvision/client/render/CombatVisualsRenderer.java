package com.shizik.anchorvision.client.render;

import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderEvents;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import com.shizik.anchorvision.client.AnchorVisionClient;
import com.shizik.anchorvision.config.AnchorVisionConfig;

public class CombatVisualsRenderer {
    private static boolean inCombat = false;
    private static BlockPos nearestAnchorPos = null;
    private static long lastKillTime = 0;
    private static final long COMBAT_DURATION = 20000; // 20 seconds

    public static void init() {
        WorldRenderEvents.AFTER_TRANSLUCENT.register(context -> {
            Minecraft client = Minecraft.getInstance();
            if (client.player == null || !AnchorVisionClient.isEnabled) {
                return;
            }

            if (inCombat) {
                if (System.currentTimeMillis() - lastKillTime > COMBAT_DURATION) {
                    inCombat = false;
                    nearestAnchorPos = null;
                    return;
                }

                Player player = client.player;
                int redRadius = AnchorVisionConfig.getRedRadius();
                int yellowRadius = AnchorVisionConfig.getYellowRadius();

                // Draw red circle around anchor
                if (nearestAnchorPos != null) {
                    drawCircle(context, nearestAnchorPos, redRadius, 1.0f, 0.0f, 0.0f, player.getY());
                }

                // Draw yellow circle around player
                BlockPos playerPos = player.blockPosition();
                drawCircle(context, playerPos, yellowRadius, 1.0f, 1.0f, 0.0f, player.getY());
            }
        });
    }

    public static void updateCombatStatus(Player player) {
        if (!AnchorVisionClient.isEnabled) {
            inCombat = false;
            return;
        }

        if (player.getLastHurtByMob() != null || player.getLastHurtMob() != null) {
            if (!inCombat) {
                inCombat = true;
                lastKillTime = System.currentTimeMillis();
                nearestAnchorPos = findNearestAnchor(player);
            } else {
                lastKillTime = System.currentTimeMillis();
            }
        } else if (inCombat && System.currentTimeMillis() - lastKillTime > COMBAT_DURATION) {
            inCombat = false;
            nearestAnchorPos = null;
        }
    }

    private static BlockPos findNearestAnchor(Player player) {
        Level level = player.level();
        BlockPos playerPos = player.blockPosition();
        double maxDistance = 32.0;
        BlockPos nearest = null;
        double nearestDistance = Double.MAX_VALUE;

        for (int x = -32; x <= 32; x++) {
            for (int y = -16; y <= 16; y++) {
                for (int z = -32; z <= 32; z++) {
                    BlockPos checkPos = playerPos.offset(x, y, z);
                    if (level.getBlockState(checkPos).getBlock() == Blocks.RESPAWN_ANCHOR) {
                        double distance = playerPos.distToCenterSqrt(checkPos);
                        if (distance < nearestDistance && distance <= maxDistance * maxDistance) {
                            nearestDistance = distance;
                            nearest = checkPos;
                        }
                    }
                }
            }
        }

        return nearest;
    }

    private static void drawCircle(WorldRenderEvents.AfterTranslucent context, BlockPos center, int radius, float r, float g, float b, double playerY) {
        // Render circles using vertex consumer
        com.mojang.blaze3d.vertex.PoseStack poseStack = context.gameRenderer().getMainCamera().getPosition().subtract(center.getX(), center.getY(), center.getZ());
        // Implementation would use proper vertex rendering
    }
}
