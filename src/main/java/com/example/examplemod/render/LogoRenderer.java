package com.example.examplemod.render;

import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.gui.GuiGraphics;
import com.example.examplemod.animation.AnimationController;
import com.example.examplemod.config.UIConstants;
import com.example.examplemod.resource.AliceTextures;

/**
 * Alice Title Screen
 * Logo 渲染器
 */
public final class LogoRenderer {

    private LogoRenderer() {
    }

    public static void render(
            GuiGraphics guiGraphics,
            AnimationController animation
    ) {

        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();

        // 获取当前 Logo 透明度
        float alpha = animation.getLogoAlpha();

        RenderSystem.setShaderColor(
                1.0F,
                1.0F,
                1.0F,
                alpha
        );

        int width = UIConstants.LOGO_RENDER_WIDTH;
        int height = UIConstants.LOGO_RENDER_HEIGHT;

        int x = UIConstants.LOGO_OFFSET_X;
        int y = UIConstants.LOGO_OFFSET_Y;

        guiGraphics.blit(
                AliceTextures.LOGO,

                x,
                y,

                width,
                height,

                0,
                0,

                UIConstants.LOGO_TEXTURE_WIDTH,
                UIConstants.LOGO_TEXTURE_HEIGHT,

                UIConstants.LOGO_TEXTURE_WIDTH,
                UIConstants.LOGO_TEXTURE_HEIGHT
        );

        // 恢复默认颜色，避免影响后续渲染
        RenderSystem.setShaderColor(
                1.0F,
                1.0F,
                1.0F,
                1.0F
        );

        RenderSystem.disableBlend();
    }

}