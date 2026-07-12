package com.example.examplemod.render;

import net.minecraft.client.gui.GuiGraphics;
import com.example.examplemod.resource.AliceTextures;
import com.example.examplemod.config.UIConstants;
import com.example.examplemod.animation.AnimationController;


/**
 * Alice Title Screen
 * Noel（角色）渲染器
 */
public final class NoelRenderer {

    private NoelRenderer() {
    }

    public static void render(
            GuiGraphics guiGraphics,
            AnimationController animation
    ) {

        // 最终渲染尺寸（保持当前比例）
        int renderHeight = UIConstants.NOEL_RENDER_HEIGHT;
        int renderWidth = UIConstants.NOEL_RENDER_WIDTH;

        // 最终停留位置（屏幕右侧）
        int finalX =
                UIConstants.DESIGN_WIDTH
                        - renderWidth
                        + UIConstants.NOEL_OFFSET_X;

        int finalY =
                UIConstants.NOEL_OFFSET_Y;

        // 动画控制当前位置
        int currentX = animation.getNoelX(finalX);

        guiGraphics.blit(
                AliceTextures.NOEL,

                currentX,
                finalY,

                renderWidth,
                renderHeight,

                UIConstants.NOEL_SOURCE_X,
                UIConstants.NOEL_SOURCE_Y,

                UIConstants.NOEL_SOURCE_WIDTH,
                UIConstants.NOEL_SOURCE_HEIGHT,

                UIConstants.NOEL_TEXTURE_WIDTH,
                UIConstants.NOEL_TEXTURE_HEIGHT
        );

    }

}