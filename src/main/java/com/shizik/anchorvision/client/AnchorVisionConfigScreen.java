package com.shizik.anchorvision.client;

import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import com.shizik.anchorvision.config.AnchorVisionConfig;

public class AnchorVisionConfigScreen extends Screen {
    private final Screen parent;
    private EditBox redRadiusInput;
    private EditBox yellowRadiusInput;

    public AnchorVisionConfigScreen(Screen parent) {
        super(Component.literal("Anchor Vision Config"));
        this.parent = parent;
    }

    @Override
    protected void init() {
        int centerX = this.width / 2;
        int centerY = this.height / 2;

        redRadiusInput = new EditBox(this.font, centerX - 100, centerY - 40, 200, 20, Component.literal("Red Radius"));
        redRadiusInput.setValue(String.valueOf(AnchorVisionConfig.getRedRadius()));
        this.addRenderableWidget(redRadiusInput);

        yellowRadiusInput = new EditBox(this.font, centerX - 100, centerY, 200, 20, Component.literal("Yellow Radius"));
        yellowRadiusInput.setValue(String.valueOf(AnchorVisionConfig.getYellowRadius()));
        this.addRenderableWidget(yellowRadiusInput);

        this.addRenderableWidget(Button.builder(Component.literal("Save"), button -> {
            try {
                int redRadius = Integer.parseInt(redRadiusInput.getValue());
                int yellowRadius = Integer.parseInt(yellowRadiusInput.getValue());
                AnchorVisionConfig.setRedRadius(redRadius);
                AnchorVisionConfig.setYellowRadius(yellowRadius);
                this.minecraft.setScreen(parent);
            } catch (NumberFormatException e) {
                // Invalid input
            }
        }).bounds(centerX - 50, centerY + 40, 100, 20).build());

        this.addRenderableWidget(Button.builder(Component.literal("Cancel"), button -> {
            this.minecraft.setScreen(parent);
        }).bounds(centerX - 150, centerY + 40, 100, 20).build());
    }

    @Override
    public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
        this.renderBackground(guiGraphics, mouseX, mouseY, partialTick);
        guiGraphics.drawCenteredString(this.font, "Anchor Vision Configuration", this.width / 2, 20, 0xFFFFFF);
        guiGraphics.drawString(this.font, "Red Radius (blocks):", this.width / 2 - 100, this.height / 2 - 55, 0xFFFFFF);
        guiGraphics.drawString(this.font, "Yellow Radius (blocks):", this.width / 2 - 100, this.height / 2 - 15, 0xFFFFFF);
        super.render(guiGraphics, mouseX, mouseY, partialTick);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
