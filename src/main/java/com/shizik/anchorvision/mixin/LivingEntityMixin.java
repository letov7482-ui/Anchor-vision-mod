package com.shizik.anchorvision.mixin;

import org.spongepowered.asm.mixin.Mixin;
import net.minecraft.world.entity.LivingEntity;

@Mixin(LivingEntity.class)
public class LivingEntityMixin {
    // Mixin for tracking combat status
}
