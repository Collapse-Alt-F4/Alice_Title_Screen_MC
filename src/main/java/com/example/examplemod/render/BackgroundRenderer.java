package com.example.examplemod.render;

import net.minecraft.client.gui.GuiGraphics;
import com.example.examplemod.resource.AliceTextures;
import com.example.examplemod.config.UIConstants;

/**
 * Alice Title Screen
 * 背景渲染器
 */
public final class BackgroundRenderer {

    private BackgroundRenderer() {
    }

    public static void render(GuiGraphics guiGraphics) {

        guiGraphics.blit(
                AliceTextures.BACKGROUND,

                0,
                0,

                UIConstants.DESIGN_WIDTH,
                UIConstants.DESIGN_HEIGHT,

                UIConstants.BACKGROUND_SOURCE_X,
                UIConstants.BACKGROUND_SOURCE_Y,

                UIConstants.BACKGROUND_SOURCE_WIDTH,
                UIConstants.BACKGROUND_SOURCE_HEIGHT,

                UIConstants.BACKGROUND_TEXTURE_WIDTH,
                UIConstants.BACKGROUND_TEXTURE_HEIGHT
        );

    }

}