package com.example.examplemod.render;
import com.example.examplemod.config.UIConstants;

import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.gui.GuiGraphics;

/**
 * Alice Title Screen
 * 覆盖层渲染器（雾、滤镜、黑幕等）
 */
public final class OverlayRenderer {

    private OverlayRenderer() {
    }

    public static void render(GuiGraphics guiGraphics) {

        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();

        guiGraphics.fill(
                0,
                0,
                UIConstants.DESIGN_WIDTH,
                UIConstants.DESIGN_HEIGHT,
                UIConstants.FOG_COLOR
        );

        RenderSystem.disableBlend();
    }

}