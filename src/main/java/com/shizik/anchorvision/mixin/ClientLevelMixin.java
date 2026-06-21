package com.shizik.anchorvision.mixin;

import org.spongepowered.asm.mixin.Mixin;
import net.minecraft.client.multiplayer.ClientLevel;
import com.shizik.anchorvision.client.render.CombatVisualsRenderer;

@Mixin(ClientLevel.class)
public class ClientLevelMixin {
    // Mixin for client level initialization
}
